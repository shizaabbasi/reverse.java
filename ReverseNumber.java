import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        sc.close();
        int original = num;
        int reversed = 0;
        int sign = (num < 0) ? -1 : 1;
        num = Math.abs(num);
        while (num != 0) {
            int digit = num % 10;             
            reversed = reversed * 10 + digit; 
            num = num / 10;                   
        }
        reversed *= sign; 
        System.out.println("Reversed number: " + reversed);
    }
}
