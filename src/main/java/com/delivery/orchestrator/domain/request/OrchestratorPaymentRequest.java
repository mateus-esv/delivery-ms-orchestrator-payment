package com.delivery.orchestrator.domain.request;

import com.delivery.orchestrator.api.dto.paymentCreditCardRequest.PaymentCreditCardRequestDTO;
import com.delivery.orchestrator.api.dto.paymentCreditCardResponse.PaymentCreditCardToOrchestratorResponseDTO;
import com.delivery.orchestrator.api.dto.paymentPixRequest.PaymentPixRequestDTO;
import com.delivery.orchestrator.api.dto.paymentPixResponse.PaymentPixToOrchestratorResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-request", url = "${url.base.payment}")
public interface OrchestratorPaymentRequest {

    @PostMapping("/payment/credit-card")
    public PaymentCreditCardToOrchestratorResponseDTO createCreditCardPayment(@RequestBody PaymentCreditCardRequestDTO paymentCreditCardRequestDTO);

    @PostMapping("/payment/generate-pix-code")
    public PaymentPixToOrchestratorResponseDTO createPIXPayment(@RequestBody PaymentPixRequestDTO paymentPixRequestDTO);

}
