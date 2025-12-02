package poscdl.carrinho_de_compras.domain.payment;

import java.math.BigDecimal;

public class PixDiscountPolicy implements DiscountPolicy {

    @Override
    public BigDecimal calculateTotal(BigDecimal subtotal) {
        return subtotal.multiply(BigDecimal.valueOf(0.90)); // 10% desconto
    }
}