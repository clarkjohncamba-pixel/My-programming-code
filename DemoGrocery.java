
package helloworld.variables;

public class DemoGrocery {

    public static void main(String[] args) {

        int ricePrice = 250;
        int vegetablesPrice = 400;
        int meatPrice = 250;

        int total, difference, product, quotient, modulus;

        total = ricePrice + vegetablesPrice + meatPrice;
        difference = vegetablesPrice - meatPrice;
        product = vegetablesPrice * meatPrice;
        quotient = vegetablesPrice / meatPrice;
        modulus = vegetablesPrice % meatPrice;

        System.out.println("The price of rice is Php " + ricePrice);
        System.out.println("The price of vegetables is Php " + vegetablesPrice);
        System.out.println("The price of meat is Php " + meatPrice);

        System.out.println("Total grocery price is Php " + total);
        System.out.println("Price difference is " + difference);
        System.out.println("Product is " + product);
        System.out.println("Quotient is " + quotient);
        System.out.println("Modulus is " + modulus);
    }
}
