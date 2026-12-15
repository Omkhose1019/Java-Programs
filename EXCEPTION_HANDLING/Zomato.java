class OrderDelayedException extends Exception {
    OrderDelayedException(String msg) {
        super(msg);
    }
}

public class Zomato {

    boolean RainStatus = true;

    boolean CheckWeather() {
        if (RainStatus == true)
            return RainStatus;
        else
            return RainStatus;
    }

    void Order(String Food) {
        boolean val = CheckWeather();
        // System.out.println(val);
        if (val == true) {
            try {
                throw new OrderDelayedException("Order Delayed Due to Rain ");
            } catch (OrderDelayedException oe) {
                oe.printStackTrace();
            }
        }else{
            System.out.println("Preparing Order..." + Food);
        }
}
    public static void main(String[] args) {
        Zomato obj = new Zomato();
        obj.Order("Biryani");
    }
}
