package com.xixin.health.dto;

import com.xixin.health.po.CheckItem;
import com.xixin.health.po.CheckItemDetail;
import com.xixin.health.po.Setmeal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetmealDetailResponse {
    private Setmeal setmeal;
    private List<CheckItemWithDetails> checkItems;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CheckItemWithDetails {
        private CheckItem checkItem;
        private List<CheckItemDetail> details;
    }
}
