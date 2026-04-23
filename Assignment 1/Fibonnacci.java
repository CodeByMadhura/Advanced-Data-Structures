import java.util.*;

public class Fibonnacci {

    static int fibo(int a){
        if(a == 0){
            return 0;
        }

        if(a == 1){
            return 1;
        }

        return fibo(a-1) + fibo(a-2);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println("n = " + n);
        // int val = fibo(n);

         for(int i=0; i < n; i++){
            System.out.print(fibo(i) + " ");
         }
    }
    
}
