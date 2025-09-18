package com.delivery.orchestrator.api.dto.payer;

import lombok.Builder;

@Builder
public record PhoneDTO(String area_code, String number) {
}
