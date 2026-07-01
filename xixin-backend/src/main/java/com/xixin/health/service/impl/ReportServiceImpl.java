package com.xixin.health.service.impl;

import com.xixin.health.dto.*;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.*;
import com.xixin.health.po.*;
import com.xixin.health.service.OrdersService;
import com.xixin.health.service.ReportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    private final OrdersMapper ordersMapper;
    private final SetmealDetailedMapper setmealDetailedMapper;
    private final CheckItemDetailMapper checkItemDetailMapper;
    private final CiReportMapper ciReportMapper;
    private final CiDetailedReportMapper ciDetailedReportMapper;
    private final OverallResultMapper overallResultMapper;
    private final OrdersService ordersService;

    public ReportServiceImpl(OrdersMapper ordersMapper, SetmealDetailedMapper setmealDetailedMapper,
                             CheckItemDetailMapper checkItemDetailMapper, CiReportMapper ciReportMapper,
                             CiDetailedReportMapper ciDetailedReportMapper, OverallResultMapper overallResultMapper,
                             OrdersService ordersService) {
        this.ordersMapper = ordersMapper;
        this.setmealDetailedMapper = setmealDetailedMapper;
        this.checkItemDetailMapper = checkItemDetailMapper;
        this.ciReportMapper = ciReportMapper;
        this.ciDetailedReportMapper = ciDetailedReportMapper;
        this.overallResultMapper = overallResultMapper;
        this.ordersService = ordersService;
    }

    /** 初始化检查项报告和明细报告，已初始化时直接返回现有报告。 */
    @Override
    @Transactional
    public ReportResponse initialize(Integer orderId) {
        Orders order = ordersMapper.findById(orderId);
        if (order == null) {
            throw BusinessException.notFound("订单不存在");
        }
        if (ciReportMapper.countByOrderId(orderId) == 0) {
            List<CheckItem> checkItems = setmealDetailedMapper.findCheckItemsBySmId(order.getSmId());
            for (CheckItem item : checkItems) {
                CiReport report = new CiReport(null, item.getCiId(), item.getCiName(), orderId);
                ciReportMapper.insert(report);
                List<CheckItemDetail> details = checkItemDetailMapper.findByCiId(item.getCiId());
                for (CheckItemDetail detail : details) {
                    CiDetailedReport reportDetail = new CiDetailedReport(null, detail.getName(), detail.getUnit(),
                            detail.getMinrange(), detail.getMaxrange(), detail.getNormalValue(),
                            detail.getNormalValueString(), detail.getType(), null, 0, report.getCirId(), orderId);
                    ciDetailedReportMapper.insert(reportDetail);
                }
            }
        }
        return getReport(orderId);
    }

    @Override
    public ReportResponse getReport(Integer orderId) {
        OrderDetailResponse orderDetail = ordersService.getById(orderId);
        List<CiReport> reports = ciReportMapper.findByOrderId(orderId);
        List<CiDetailedReport> details = ciDetailedReportMapper.findByOrderId(orderId);
        Map<Integer, List<CiDetailedReport>> detailMap = new LinkedHashMap<>();
        for (CiDetailedReport detail : details) {
            detailMap.computeIfAbsent(detail.getCiId(), id -> new ArrayList<>()).add(detail);
        }
        List<ReportItemResponse> items = reports.stream()
                .map(report -> new ReportItemResponse(report, detailMap.getOrDefault(report.getCirId(), List.of())))
                .toList();
        return new ReportResponse(orderDetail, items, overallResultMapper.findByOrderId(orderId));
    }

    /** 批量保存检查明细，并按数据库 type 规则计算 isError。 */
    @Override
    @Transactional
    public ReportResponse updateDetails(Integer orderId, ReportBatchUpdateRequest request) {
        if (ciReportMapper.countByOrderId(orderId) == 0) {
            throw BusinessException.badRequest("报告尚未初始化");
        }
        for (ReportDetailUpdateRequest item : request.getDetails()) {
            CiDetailedReport existing = ciDetailedReportMapper.findByIdAndOrderId(item.getCidrId(), orderId);
            if (existing == null) {
                throw BusinessException.notFound("报告明细不存在或不属于当前订单");
            }
            int isError = calculateError(existing, item);
            ciDetailedReportMapper.updateValue(item.getCidrId(), orderId, item.getValue(), isError);
        }
        return getReport(orderId);
    }

    /** 归档报告：重写总检结论并将订单状态改为 2。 */
    @Override
    @Transactional
    public ReportResponse complete(Integer orderId, ReportCompleteRequest request) {
        if (ciReportMapper.countByOrderId(orderId) == 0) {
            throw BusinessException.badRequest("报告尚未初始化");
        }
        if (ciDetailedReportMapper.findByOrderId(orderId).isEmpty()) {
            throw BusinessException.badRequest("检查明细不存在");
        }
        overallResultMapper.deleteByOrderId(orderId);
        for (OverallResultRequest resultRequest : request.getOverallResults()) {
            overallResultMapper.insert(new OverallResult(null, resultRequest.getTitle(), resultRequest.getContent(), orderId));
        }
        ordersMapper.updateState(orderId, 2);
        return getReport(orderId);
    }

    @Override
    public List<ReportResponse> listArchivedByUser(String userId) {
        return ordersService.listByUser(userId, 2).stream()
                .map(order -> getReport(order.getOrder().getOrderId()))
                .toList();
    }

    private int calculateError(CiDetailedReport existing, ReportDetailUpdateRequest request) {
        int type = existing.getType() == null ? 5 : existing.getType();
        String value = request.getValue();
        if (type == 1) {
            double number;
            try {
                number = Double.parseDouble(value == null ? "" : value.trim());
            } catch (NumberFormatException ex) {
                throw BusinessException.badRequest(existing.getName() + "必须填写数字");
            }
            Double min = existing.getMinrange();
            Double max = existing.getMaxrange();
            return (min != null && number < min) || (max != null && number > max) ? 1 : 0;
        }
        if (type == 2) {
            String normal = existing.getNormalValue() == null ? "" : existing.getNormalValue().trim();
            String actual = value == null ? "" : value.trim();
            return normal.equals(actual) ? 0 : 1;
        }
        if (type == 3 || type == 4) {
            return request.getIsError() == null ? 0 : request.getIsError();
        }
        return request.getIsError() == null ? 0 : request.getIsError();
    }
}
