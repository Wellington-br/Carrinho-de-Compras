package poscdl.carrinho_de_compras.dto;

import poscdl.carrinho_de_compras.domain.payment.PaymentType;

import java.math.BigDecimal;
import java.util.List;

public class CartResponseDTO {
    private Long id;
    private List<CartItemResponseDTO> items;
    private BigDecimal subtotal;
    private BigDecimal total;
    private PaymentType paymentType;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public List<CartItemResponseDTO> getItems() { return items; }
    public void setItems(List<CartItemResponseDTO> items) { this.items = items; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public PaymentType getPaymentType() { return paymentType; }
    public void setPaymentType(PaymentType paymentType) { this.paymentType = paymentType; }
}