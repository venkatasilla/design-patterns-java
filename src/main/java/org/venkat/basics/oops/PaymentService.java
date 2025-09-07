package org.venkat.basics.oops;

import java.util.HashMap;

public class PaymentService {
    private HashMap<String, IPayment> paymentMethodsHashMap;

    PaymentService(){
        paymentMethodsHashMap = new HashMap<>();
    }
    public void addPaymentMethod(String paymentType, IPayment paymentMethod){
        paymentMethodsHashMap.put(paymentType, paymentMethod);
    }

    public void makePayment(String paymentType){
        IPayment paymentMethod = paymentMethodsHashMap.get(paymentType);
        paymentMethod.pay(); //Run Time Polymorphism.
    }


}
