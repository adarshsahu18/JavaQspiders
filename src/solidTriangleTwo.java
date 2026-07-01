import java.util.Scanner;

public class solidTriangleTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      System.out.print("enter the number: ");
      int n = input.nextInt();
      for(int i = 1;  i <= n; i++){
            for(int j = 1;  j<=n; j++){
                if(j>=i)
                System.out.print("* ");
                else{
                System.out.print("  ");
                }
            }
            System.out.println();

            
        }
    }
    
}
