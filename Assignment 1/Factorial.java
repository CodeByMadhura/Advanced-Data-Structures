import java.util.Scanner;

public class Factorial {

    static int fact(int a){
        if(a == 1 || a == 0){
            return 1;
        }else{
            return a * fact(a - 1);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

        int val = fact(n);
        System.out.println(val);

    }
}