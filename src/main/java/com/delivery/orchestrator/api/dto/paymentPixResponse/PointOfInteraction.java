package com.delivery.orchestrator.api.dto.paymentPixResponse;

import lombok.Builder;

@Builder
public record PointOfInteraction(
        TransactionData transaction_data) {
}