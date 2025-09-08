import java.util.Scanner;
 //when dont know the how many times need to run use while loop.
//example : user enters the value how many times and it need to stop when user enters x;
public class whileloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int i = 1; //initialization
        while(i<=n){ //condition
            System.out.println("sandy");
            i++; //increement
        }
    }
}
