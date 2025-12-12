
//Check if a number is palindrome.

import java.util.Scanner;

class j9{
    public static void main(String[] args) {
        System.out.print("Enter a number =");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = n;
        int rev=0;
        while (m!=0){
            int Dig=m%10;
            rev=rev*10+Dig;
            m=m/10;

    }
    if(n==rev){
        System.out.println(n+ " number is palindrom");
    }
    else{
        System.out.println(n+"number is not palindrom");
    }
}
}