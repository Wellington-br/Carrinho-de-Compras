package poscdl.carrinho_de_compras.dto;

import poscdl.carrinho_de_compras.domain.payment.PaymentType;

public class UpdatePaymentTypeRequestDTO {
    private PaymentType paymentType;

    public PaymentType getPaymentType() { return paymentType; }
    public void setPaymentType(PaymentType paymentType) { this.paymentType = paymentType; }
}