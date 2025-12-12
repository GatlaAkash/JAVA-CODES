//Check if a number is even or odd.

import java.util.Scanner;

class j4{
    public static void main(String[] args) {
        System.out.print("enter the n =");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();

       
         
        if(n%2==0){
            System.out.println(n + " is an even number");
        }
        else{
            System.out.println(n + " is an odd number");
        }
       sc.close();

    }
}