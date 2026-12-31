import java.util.*;

public class add{

    
    public static int add_numbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        int result = add_numbers(num1, num2);

        System.out.println("Addition = " + result);

        sc.close();
    }
}
