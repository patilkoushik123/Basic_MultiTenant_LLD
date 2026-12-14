package saas_subscription_platform.PaymentTypeFactory;


import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* 
 * Key points for factory design:
 * 1. Seperate Object Creation Especially in Factory class,but that creation of object works in java,When it comes Spring for Each class spring will create instance 
 *     automatically by @component. So Instead of creating an object here again,we will use already created instance and based on business logic needs such as if i need razaorpay then factory class helps in tends to interact with the method through razorpay class instance which is in razorpay class 
 * 2. So how Factory class helps in providing correct instance based on logics needs,its simple ,it happens by hashmap or enummap.
 * mapping is logic type(razorpay,paypal) -> its instance
 *  example: razorpay -> razorpay instance.
 *  
 *  so we will call the functional needed method with the helps of instance ,so we will get exact result (example : selected razorpay, factory class called method by razorpay instance,we will get then information from razorpay class)
 * 3.Using this concept helps in fast fetching O(1)  rather than using if else provides time constraints.
 * 
 * 4.Also We use Interface for 2 things:
 * 1. when we use common methods in multiple classes(razorpay,paypal etc..)
 * 2. When we want to call the class,if we have multiple classes,and if we want to call all classes it is tough,so we use interface ,and implements for each class,so at the time using those classes for creating an instance or object,we will use interface name rather than all class names ,this helps in simplicity of code
 * 
 * Role of the Interface (PaymentGateway):
We use an interface for two main reasons:
Shared Contract: It enforces common method signatures across multiple implementations (RazorpayPaymentGateway, PayPalPaymentGateway, StripePaymentGateway), ensuring every gateway behaves consistently.
Loose Coupling & Polymorphism: Instead of referencing concrete classes everywhere or writing separate handling logic for each provider, callers (PaymentGatewayFactory) interact through the single PaymentGateway interface type (such as List<PaymentGateway> or Map<PaymentGatewayType, PaymentGateway>). This keeps the code clean, simplified, and extensible when adding new gateways.
 
 * If we not use Interface then we it is not possible to use common Interface name to access the different classes,
 * Manually we have to inject the instance of each class,which leads to code will be not simplified .
 example:  public PaymentGatewayFactory(
            RazorpayPaymentGateway razorpay,
            StripePaymentGateway stripe,
            PayPalPaymentGateway paypal) {
        gatewayMap.put(PaymentGatewayType.RAZORPAY, razorpay);
        gatewayMap.put(PaymentGatewayType.STRIPE, stripe);
        gatewayMap.put(PaymentGatewayType.PAYPAL, paypal);
    }
    
    see here,for suppose classes increase we can to inject so many class instance,which looks not simplified code,so we can use interface for required classes.
 * Also,we have map manually.
 * Poor scalability: Every new gateway requires changing the factory constructor and adding another manual mapping entry.
 * Tight coupling & clutter: The factory becomes tightly coupled to concrete classes and harder to read as providers grow.
 
 
 
*/




@Component
public class PaymentGatewayFactory {

    private final Map<paymentGatewayType, PaymentGateway> gatewayMap;

    public PaymentGatewayFactory(List<PaymentGateway> gateways) {
        this.gatewayMap = new EnumMap<>(paymentGatewayType.class);
        for (PaymentGateway gateway : gateways) {
            this.gatewayMap.put(gateway.getGatewayType(), gateway);
        }
    }

    // Resolves the object from the Map and runs PaymentProcess right inside the factory
    public void processPayment(paymentGatewayType gatewayType, String tenantId, String currency, BigDecimal amount) {
        PaymentGateway gateway = gatewayMap.get(gatewayType);
        if (gateway == null) {
            throw new IllegalArgumentException("No PaymentGateway registered for: " + gatewayType);
        }
        gateway.PaymentProcess(tenantId, currency, amount);
    }
}