package com.babu.java17.sealedclasses;

//1. Sealed interface restricts which types can implement it
sealed interface PaymentMethod permits CreditCard, UpiPayment, NetBanking {
 double amount();
}

//2. Permitted subtype 1: Records are implicitly 'final'
record CreditCard(String cardNumber, double amount) implements PaymentMethod {}

//3. Permitted subtype 2: Another immutable Record
record UpiPayment(String upiId, double amount) implements PaymentMethod {}

//4. Permitted subtype 3: 'non-sealed' opens this branch back up for normal inheritance
non-sealed class NetBanking implements PaymentMethod {
 private final String bankName;
 private final double amount;

 public NetBanking(String bankName, double amount) {
     this.bankName = bankName;
     this.amount = amount;
 }

 public String bankName() {
     return bankName;
 }

 @Override
 public double amount() {
     return amount;
 }
}

public class SealedClassDemo {

 public static void main(String[] args) {
     PaymentMethod p1 = new CreditCard("XXXX-1234", 2500.00);
     PaymentMethod p2 = new UpiPayment("babu@upi", 450.00);
     PaymentMethod p3 = new NetBanking("HDFC Bank", 10000.00);

     processPayment(p1);
     processPayment(p2);
     processPayment(p3);
 }

 static void processPayment(PaymentMethod payment) {
     if (payment instanceof CreditCard cc) {
         System.out.println("Processing Credit Card " + cc.cardNumber() + " for Rs. " + cc.amount());
     } else if (payment instanceof UpiPayment upi) {
         System.out.println("Processing UPI ID " + upi.upiId() + " for Rs. " + upi.amount());
     } else if (payment instanceof NetBanking nb) {
         System.out.println("Processing NetBanking via " + nb.bankName() + " for Rs. " + nb.amount());
     }
 }
}

