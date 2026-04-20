package com.abacatepay.model.v2.transparent;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransparentListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String status;

    public static TransparentListQuery empty() {
        return TransparentListQuery.builder().build();
    }
}
