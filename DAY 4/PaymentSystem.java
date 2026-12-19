interface Payment{
    void modePayment();
    void displayMessage();
}

class UPI implements Payment{
    @Override
    public void modePayment(){
        System.out.println("UPI paymnet");
    } 

    @Override
    public void displayMessage(){
        System.out.println("payment done via upi");
    }


}
class CreditCard implements Payment{
    @Override
    public void modePayment(){
        System.out.println("credit card payment");
    }


    @Override
    public void displayMessage(){
        System.out.println("payment done via upi");
    }

}

// DebitCard class
class DebitCard implements Payment {

    @Override
    public void modePayment() {
        System.out.println("Debit card payment");
    }

    @Override
    public void displayMessage() {
        System.out.println("Payment done via Debit Card");
    }
}
// create a class for DebitCard and implement interface payment

class PaymentSystem{
    public static void main(String[] args){
      UPI upi = new UPI();
        upi.modePayment();
        upi.displayMessage();

        CreditCard cc = new  CreditCard();
        cc.modePayment();
        cc.displayMessage();

        DebitCard dc = new DebitCard();
        dc.modePayment();
        dc.displayMessage();
        
         
    }

}