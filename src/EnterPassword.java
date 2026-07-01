import java.util.Scanner;
public class EnterPassword {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("enter the password: ");
       int enterPassword;
       
       do { 
           enterPassword = input.nextInt();
           int password = 1234;
           if(password != 1234){
            System.out.println("invalid password, enter again");
           }

       } while (enterPassword != 1234);
       System.out.println("unlocked");
       

 
    }


}
