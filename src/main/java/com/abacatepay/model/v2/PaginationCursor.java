package com.abacatepay.model.v2;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaginationCursor {
    private Boolean hasMore;
    private String next;
    private String before;
}
