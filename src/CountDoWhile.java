import java.util.Scanner;
public class CountDoWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number that you want to count: ");
        int num = input.nextInt();
        int temp = num;
        int count = 0;

    do { 
        count++;
        num = num/10;
    } while (num!=0);
    System.out.println("count of " + temp + " is " + count);
    }


}
