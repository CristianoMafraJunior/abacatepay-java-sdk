package com.abacatepay.model.v2.pix;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PixGetQuery {
    private String id;
    private String externalId;
}
