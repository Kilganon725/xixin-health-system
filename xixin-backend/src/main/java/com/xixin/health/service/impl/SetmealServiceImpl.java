package com.xixin.health.service.impl;

import com.xixin.health.dto.SetmealDetailResponse;
import com.xixin.health.dto.SetmealDetailRow;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.SetmealMapper;
import com.xixin.health.po.CheckItem;
import com.xixin.health.po.CheckItemDetail;
import com.xixin.health.po.Setmeal;
import com.xixin.health.service.SetmealService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class SetmealServiceImpl implements SetmealService {
    private final SetmealMapper setmealMapper;

    public SetmealServiceImpl(SetmealMapper setmealMapper) {
        this.setmealMapper = setmealMapper;
    }

    @Override
    public List<Setmeal> listByType(Integer type) {
        if (type == null || (type != 0 && type != 1)) {
            throw BusinessException.badRequest("套餐类型只能为0或1");
        }
        return setmealMapper.findByType(type);
    }

    /** 使用一次 join 查询结果组装套餐、检查项和检查明细。 */
    @Override
    public SetmealDetailResponse getDetail(Integer smId) {
        List<SetmealDetailRow> rows = setmealMapper.findDetailRows(smId);
        if (rows.isEmpty()) {
            throw BusinessException.notFound("套餐不存在");
        }
        SetmealDetailRow first = rows.get(0);
        Setmeal setmeal = new Setmeal(first.getSmId(), first.getSmName(), first.getSmType(), first.getPrice());
        Map<Integer, SetmealDetailResponse.CheckItemWithDetails> grouped = new LinkedHashMap<>();
        for (SetmealDetailRow row : rows) {
            if (row.getCiId() == null) {
                continue;
            }
            grouped.computeIfAbsent(row.getCiId(), id -> new SetmealDetailResponse.CheckItemWithDetails(
                    new CheckItem(row.getCiId(), row.getCiName(), row.getCiContent(), row.getMeaning(), row.getCiRemarks()),
                    new ArrayList<>()));
            if (row.getCdId() != null) {
                grouped.get(row.getCiId()).getDetails().add(new CheckItemDetail(row.getCdId(), row.getDetailName(),
                        row.getUnit(), row.getMinrange(), row.getMaxrange(), row.getNormalValue(),
                        row.getNormalValueString(), row.getDetailType(), row.getCiId(), row.getDetailRemarks()));
            }
        }
        return new SetmealDetailResponse(setmeal, new ArrayList<>(grouped.values()));
    }
}
