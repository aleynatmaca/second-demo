import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("COFFEE SHOP MENU");
        System.out.println("A → Americano → $3.00 \n" +
                "C → Cappuccino → $3.75 \n" +
                "L → Latte → $4.00 \n" +
                "E → Espresso → $2.50 \n");

        System.out.print("Enter Your Choice (A-C-L OR E): ");
        char choice = sc.next().charAt(0);
        String s = coffeeShop.coffeeName(choice);
        System.out.println("The choice is: " + s);
        //fjhkj
        //jgj
    }
}
