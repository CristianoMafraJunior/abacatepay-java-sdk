package com.abacatepay.model.v2.pix;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PixDestination {
    private String key;
    private PixKeyType type;
}
