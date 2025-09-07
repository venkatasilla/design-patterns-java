package org.venkat.basics.oops;

public class PaymentClientMain {

    private static final String DB_CARD = "DBCARD";
    private static final String CC_CARD = "CCCARD";
    private static final String UPI    = "UPI";
    public static void main(String[] args){
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod(DB_CARD, new DebitCard("DD12345","Venkata Silla"));
        ps.addPaymentMethod(CC_CARD, new CreditCard("CC12345", "Venkata Silla"));
        ps.addPaymentMethod(UPI, new UPI("UPI-Number"));

        ps.makePayment(CC_CARD);
        ps.makePayment(UPI);
    }
}
