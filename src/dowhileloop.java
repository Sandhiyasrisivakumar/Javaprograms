import java.util.Scanner;

public class dowhileloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //do{
        //
        // }while(condition)
        //atleast once it will execute
        int i=1;
        do{
            System.out.println(i);
            i++;
        }while(i<=5);

        int s = 1;
        do{
            System.out.println("hello");//even condition fails it will be executed
        }while (s!=1);
    }
}
