package org.venkat.basics.oops;

public class UPI implements IPayment{

    private String upiID;

    UPI(String upiID){
        this.upiID = upiID;
    }
    @Override
    public void pay() {
        System.out.println("Payment through UPI");
    }
}
