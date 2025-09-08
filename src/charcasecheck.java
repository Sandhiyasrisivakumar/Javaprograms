import java.util.Scanner;

public class charcasecheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);//giving string and taking charcfrom it.
        if(ch>='a' && ch<='z'){
            System.out.println("lowercase");
        }
        else{
            System.out.println("uppercase");
        }
        System.out.println(ch);


    }
}
