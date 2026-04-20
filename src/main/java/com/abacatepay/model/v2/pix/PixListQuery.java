package com.abacatepay.model.v2.pix;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PixListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String externalId;
    private String status;

    public static PixListQuery empty() {
        return PixListQuery.builder().build();
    }
}
