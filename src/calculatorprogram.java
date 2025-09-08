import java.util.Scanner;
//until user enter X or x it run
public class calculatorprogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int res = 0;
        System.out.println("enter operator");
        while(true){//infinite while loop looks
            //taking operator as input

            char op = sc.next().trim().charAt(0);//in string taking first charater
            if(op=='+' || op=='-' || op=='*' || op=='/' || op=='%'){
                //input 2numbers;
                System.out.println("enter num1");
                int num1 = sc.nextInt();
                System.out.println("enter num2");
                int num2 = sc.nextInt();
                if(op=='+'){
                    res = num1+num2;

                }
                if(op=='-'){
                    res = num1-num2;

                }
                if(op=='*'){
                    res = num1*num2;

                }
                if(op=='/'){
                   if(num2!=0){
                       res = num1/num2;
                   }

                }
                if(op=='%'){
                    res = num1%num2;

                }

            } else if (op=='X' || op=='x') {
                break;
            }
            else{
                System.out.println("invalid");
            }
            System.out.println(res);
        }

    }
}
//C:/Users/mahaa/IdeaProjects/conditionloops/.git/