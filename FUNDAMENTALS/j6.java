
import java.util.Scanner;

//Calculate factorial of a number.

class j6{
    public static void main(String[] args) {
        System.out.print("Enter a number = ");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int fac=1;
    
    for(int i=n;i>=1;i--){
        fac = fac * i;

    }
    System.out.println(fac);
        
    }
}
