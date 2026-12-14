package saas_subscription_platform.PaymentTypeFactory;

import java.math.BigDecimal;

public record PaymentRequestDTO(
        paymentGatewayType gatewayType,
        String tenantId,
        String currency,
        BigDecimal amount
) {
	
}