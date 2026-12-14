package saas_subscription_platform.PaymentTypeFactory;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class PayPalPaymentGateway implements PaymentGateway {

    @Override
    public paymentGatewayType getGatewayType() {
        return paymentGatewayType.PAYPAL;
    }

    @Override
    public void PaymentProcess(String tenantId, String currency, BigDecimal amount) {
        System.out.println("PayPal [" + currency + "] charge of " + amount + " for tenant " + tenantId);
    }
}