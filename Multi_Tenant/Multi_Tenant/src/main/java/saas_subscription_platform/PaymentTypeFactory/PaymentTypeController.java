package saas_subscription_platform.PaymentTypeFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentTypeController {

    private final PaymentGatewayFactory paymentGatewayFactory;

    public PaymentTypeController(PaymentGatewayFactory paymentGatewayFactory) {
        this.paymentGatewayFactory = paymentGatewayFactory;
    }

    @PostMapping
    public ResponseEntity<String> processPayment(@RequestBody PaymentRequestDTO request) {
        paymentGatewayFactory.processPayment(
                request.gatewayType(),
                request.tenantId(),
                request.currency(),
                request.amount()
        );
        return ResponseEntity.ok("Dispatched payment to " + request.gatewayType());
    }
}