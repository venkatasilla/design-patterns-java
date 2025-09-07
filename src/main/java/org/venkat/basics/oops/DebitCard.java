package org.venkat.basics.oops;

public class DebitCard extends Card implements IPayment{
    public DebitCard(String cardNum, String userName) {
        super(cardNum, userName);
    }

    @Override
    public void pay() {
        System.out.println("Making payment via CreditCard");
    }
}
