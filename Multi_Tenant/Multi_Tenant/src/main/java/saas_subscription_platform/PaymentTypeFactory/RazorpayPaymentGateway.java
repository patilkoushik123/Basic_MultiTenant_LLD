package saas_subscription_platform.PaymentTypeFactory;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class RazorpayPaymentGateway implements PaymentGateway {

    @Override
    public paymentGatewayType getGatewayType() {
        return paymentGatewayType.RAZORPAY;
    }

    @Override
    public void PaymentProcess(String tenantId, String currency, BigDecimal amount) {
        System.out.println("Razorpay [" + currency + "] charge of " + amount + " for tenant " + tenantId);
    }
}