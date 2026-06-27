  interface Payment {
      void validate();
      void process();
      void confirm();
}

  class UPIPayment implements Payment {
    @Override
      public void validate() {
        System.out.println("Validating UPI ID");
    }
    @Override
      public void process() {
        System.out.println("Processing UPI Payment");
    }
    @Override
      public void confirm() {
        System.out.println("UPI payment confirmed");
    }
}

  class CardPayment implements Payment {
    @Override
      public void validate() {
        System.out.println("Validating Card Number");
    }
    @Override
      public void process() {
        System.out.println("Processing Card Payment");
    }
    @Override
      public void confirm() {
        System.out.println("Card payment confirmed");
    }
}
  class NetBankingPayment implements Payment {
    @Override
      public void validate() {
        System.out.println("Validating NetBanking ID");
    }
    @Override
      public void process() {
        System.out.println("Processing NetBanking Payment");
    }
    @Override
      public void confirm() {
        System.out.println("NetBanking payment confirmed");
    }
}

// Abstract Creator 
abstract class PaymentProcessor {

    // Factory Method
    public abstract Payment createPayment();

    // Concrete Method
    public void executePayment() {
        Payment p = createPayment();
        System.out.println("Payment method initialized");

        p.validate();
        p.process();
        p.confirm();
    }
}
  class UPIProcessor extends PaymentProcessor {
    @Override
    public Payment createPayment() {
        return new UPIPayment();
    }
}
  class CardProcessor extends PaymentProcessor {
    @Override
    public Payment createPayment() {
        return new CardPayment();
    }
}
  class NetBankingProcessor extends PaymentProcessor {
    @Override
    public Payment createPayment() {
        return new NetBankingPayment();
    }
}
public class FactoryPattern {
      public static void main(String[] args) {
        PaymentProcessor p1 = new UPIProcessor();
        p1.executePayment();
        System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
        PaymentProcessor p2 = new CardProcessor();
        p2.executePayment();
        System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
        PaymentProcessor p3 = new NetBankingProcessor();
        p3.executePayment();
        System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
    }
}