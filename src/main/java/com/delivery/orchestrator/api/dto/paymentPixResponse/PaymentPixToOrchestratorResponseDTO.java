package com.delivery.orchestrator.api.dto.paymentPixResponse;

import com.delivery.orchestrator.comuns.enums.PaymentMethod;
import com.delivery.orchestrator.comuns.enums.PaymentStatus;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record PaymentPixToOrchestratorResponseDTO(
                UUID id,
                UUID orderIDFK,
                UUID customerIDFK,
                LocalDateTime paymentDate,
                PaymentMethod paymentMethod,
                Long idPaymentMercadoPago, 
                PaymentStatus paymentStatus,
                String statusDetailPaymentMercadoPago, 
                BigDecimal transactionAmount, 
                PointOfInteraction point_of_interaction) {
}
