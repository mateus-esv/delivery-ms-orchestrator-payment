package com.delivery.orchestrator.api;

import com.delivery.orchestrator.api.dto.paymentCreditCardRequest.PaymentCreditCardRequestDTO;
import com.delivery.orchestrator.api.dto.paymentPixRequest.PaymentPixRequestDTO;
import com.delivery.orchestrator.domain.service.OrchestratorPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orchestrator-payment")
public class OrchestratorPaymentController {

    @Autowired
    private OrchestratorPaymentService service;

    // recebo a notificação de delivery-ms-payment sobre o status do pagamento por pix
    @PostMapping("/pix/notify")
    public void notifyPix(@RequestBody String status){
        System.out.println("Status do pagamento por pix: "+status);
    }

    // recebo a notificação de delivery-ms-payment sobre o status do pagamento por cartão de crédito
    @PostMapping("/credit-card/notify")
    public void notifyCreditCard(@RequestBody String status){
        System.out.println("Status do pagamento por cartão de crédito: "+status);
    }

    @PostMapping("/credit-card")
    public void creditCard(@RequestBody PaymentCreditCardRequestDTO paymentCreditCardRequestDTO){
        service.createCreditCardPayment(paymentCreditCardRequestDTO);
    }

    @PostMapping("/generate-pix-code")
    public void generatePixCode(@RequestBody PaymentPixRequestDTO paymentPixRequestDTO){
        service.createPIXPayment(paymentPixRequestDTO); // retorna o codigo pix e o qrcode para pessoa pagar
    }
}
