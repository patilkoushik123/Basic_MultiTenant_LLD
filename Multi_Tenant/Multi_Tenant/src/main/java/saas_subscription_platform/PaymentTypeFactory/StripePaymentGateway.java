package saas_subscription_platform.PaymentTypeFactory;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class StripePaymentGateway implements PaymentGateway {

    @Override
    public paymentGatewayType getGatewayType() {
        return paymentGatewayType.STRIPE;
    }

    @Override
    public void PaymentProcess(String tenantId, String currency, BigDecimal amount) {
        System.out.println("Stripe [" + currency + "] charge of " + amount + " for tenant " + tenantId);
    }
}