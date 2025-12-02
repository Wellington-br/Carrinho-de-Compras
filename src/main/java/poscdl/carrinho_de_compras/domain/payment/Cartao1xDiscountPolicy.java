package poscdl.carrinho_de_compras.domain.payment;

import java.math.BigDecimal;

public class Cartao1xDiscountPolicy implements DiscountPolicy {

    @Override
    public BigDecimal calculateTotal(BigDecimal subtotal) {
        return subtotal.multiply(BigDecimal.valueOf(0.95)); // 5% desconto
    }
}