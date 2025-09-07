package org.venkat.basics.oops;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
abstract public class Card implements IPayment{
    private String cardNum;
    private String userName;

}
