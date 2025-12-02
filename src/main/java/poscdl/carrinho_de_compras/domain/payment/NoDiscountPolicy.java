package poscdl.carrinho_de_compras.domain.payment;

import java.math.BigDecimal;

public class NoDiscountPolicy implements DiscountPolicy {

    @Override
    public BigDecimal calculateTotal(BigDecimal subtotal) {
        return subtotal;
    }
}