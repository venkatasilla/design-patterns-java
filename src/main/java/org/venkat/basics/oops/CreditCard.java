package org.venkat.basics.oops;

public class CreditCard extends Card implements IPayment{
    public CreditCard(String cardNum, String userName) {
        super(cardNum, userName);
    }

    @Override
    public void pay() {
        System.out.println("Making payment via CreditCard");
    }
}
