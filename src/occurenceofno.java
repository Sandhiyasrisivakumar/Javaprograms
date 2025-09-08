import java.util.Scanner;

public class occurenceofno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
         //Q: occurence of number in given number example=133345633 occurence of 3 is 5.
        int req = sc.nextInt();
        int count=0;
        while(n>0){
            int rem = n%10;
            if(rem==req){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}
