package com.abacatepay.model.v2.webhook;

import com.abacatepay.model.v2.PaginationCursor;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WebhookListEnvelope {
    private List<Webhook> data;
    private Boolean success;
    private String error;
    private PaginationCursor pagination;

    public WebhookListEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
