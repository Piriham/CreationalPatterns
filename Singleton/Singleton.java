class Logger {
    // this is the singleton instance to be initialized
    private static volatile Logger instance;
    // this is to access the singleton instance
    public static Logger getInstance() {
        if (instance == null) {
            synchronized(Logger.class) {
                if (instance == null)  {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }
    public void log(String message) {
        System.out.println("The message is: "+message);
    }
}
class UserService {
    public void createUser() {
        Logger l = Logger.getInstance();
        l.log("User Created");
    }
}
class OrderPlaced {
    public void placeOrder() {
        Logger l = Logger.getInstance();
        l.log("Order Placed");
    }
}
class PaymentService {
    public void createPayment() {
        Logger l = Logger.getInstance();
        l.log("Payment Created");
    }
}
public class Singleton {
    public static void main(String[] args) {
        UserService u = new UserService();
        u.createUser();
        System.out.println("");
        OrderPlaced o = new OrderPlaced();
        o.placeOrder();
        System.out.println("");
        PaymentService p = new PaymentService();
        p.createPayment();
        System.out.println("");
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();
        Logger l3 = Logger.getInstance();
        System.out.println("Same instance? " + (l1 == l2 && l2 == l3));

    }
}