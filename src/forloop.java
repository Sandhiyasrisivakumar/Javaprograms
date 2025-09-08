import java.util.Scanner;
//when you know how many times need to run;
//example: print from 1to10
public class forloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //for(initialization;condition;increement/decreement)
        //print no from 1to5.
        for(int i = 1;i<=5;i++){
            System.out.println(i);
        }


        //print no from 1 to n
        for(int i=1;i<=n;i++){
            System.out.println(i + " ");

        }


    }
}
