
package helloworld.variables;

public class DemoHotel1 {

    public static void main(String[] args) {

        double roomRate = 1500.50, serviceFee = 250.75, total;

        total = roomRate + serviceFee;
        System.out.println("The total hotel payment is " + total);

        total = roomRate * serviceFee;
        System.out.println("The product of the room rate and service fee is " + total);
    }
}
