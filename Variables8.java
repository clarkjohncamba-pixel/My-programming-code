
package helloworld.variables;

public class Variables8 {

    public static void main(String[] args) {

        int num1 = 5, num2 = 10, num3, num4;

        num3 = ++num2;
        num4 = num1++;

        num2++;

        System.out.println("The value of num1 is " + num1);
        System.out.println("The value of num2 is " + num2);
        System.out.println("The value of num3 is " + num3);
        System.out.println("The value of num4 is " + num4);

    }
}
