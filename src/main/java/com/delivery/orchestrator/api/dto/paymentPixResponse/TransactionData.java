package com.delivery.orchestrator.api.dto.paymentPixResponse;

import lombok.Builder;

@Builder
public record TransactionData(
        String qr_code,
        String qr_code_base64) {
}