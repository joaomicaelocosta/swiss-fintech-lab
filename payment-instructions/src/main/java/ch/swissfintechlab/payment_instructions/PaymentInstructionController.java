package ch.swissfintechlab.payment_instructions;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import java.math.BigDecimal;

@RestController
public class PaymentInstructionController {

    public record PaymentRequest(BigDecimal amount, String currency) {}

    @PostMapping("/payment-instructions")
    public String submit(@RequestBody PaymentRequest request) {
        return "Received " + request.amount() + " " + request.currency();
    }
}

