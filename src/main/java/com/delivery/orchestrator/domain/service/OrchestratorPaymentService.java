package com.delivery.orchestrator.domain.service;

import com.delivery.orchestrator.api.dto.paymentCreditCardRequest.PaymentCreditCardRequestDTO;
import com.delivery.orchestrator.api.dto.paymentCreditCardResponse.PaymentCreditCardResponseDTO;
import com.delivery.orchestrator.api.dto.paymentCreditCardResponse.PaymentCreditCardToOrchestratorResponseDTO;
import com.delivery.orchestrator.api.dto.paymentPixRequest.PaymentPixRequestDTO;
import com.delivery.orchestrator.api.dto.paymentPixResponse.PaymentPixToOrchestratorResponseDTO;
import com.delivery.orchestrator.domain.request.OrchestratorPaymentRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrchestratorPaymentService {

    @Autowired
    private OrchestratorPaymentRequest request;

    public void createCreditCardPayment(PaymentCreditCardRequestDTO paymentCreditCardRequestDTO){
        PaymentCreditCardToOrchestratorResponseDTO paymentCreditCardToOrchestratorResponseDTO = request.createCreditCardPayment(paymentCreditCardRequestDTO);
        System.out.println(paymentCreditCardToOrchestratorResponseDTO);
    }

    public void createPIXPayment(PaymentPixRequestDTO paymentPixRequestDTO){
        PaymentPixToOrchestratorResponseDTO paymentPixToOrchestratorResponseDTO = request.createPIXPayment(paymentPixRequestDTO);
        System.out.println(paymentPixToOrchestratorResponseDTO.point_of_interaction().transaction_data().qr_code_base64());
    }

}
