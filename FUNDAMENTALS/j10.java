
//100 prime numbers
class j10{
    public static void main(String[] args) {
        int m= 100;
        int num=2;
        
         int d=1;
        while(m!=0){
            int count=0;
           for(int i=1;i<=num/2;i++){
                   if(num%i==0){
                      count++;
                    }
            } 
          if(count <=1 ){
              System.out.println(num+" is a prime number" + d);
              m--;
              d++;
           }
         num++; 
      }
    }
}