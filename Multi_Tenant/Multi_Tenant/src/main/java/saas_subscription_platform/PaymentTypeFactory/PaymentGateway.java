package saas_subscription_platform.PaymentTypeFactory;

import java.math.BigDecimal;

public interface PaymentGateway {
	paymentGatewayType getGatewayType();

    void PaymentProcess(String tenantId, String currency, BigDecimal amount);
}
