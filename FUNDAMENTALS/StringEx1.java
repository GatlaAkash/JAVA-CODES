public class StringEx1{
    public static void main(String[] args) {


        //String Traversal
        String s = "The Akash";
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            System.out.println(c);
        }
        System.out.println();
        System.out.println();


        //String ASCII values
        String s1= "The Bunny";
        for(int i = 0;i<s1.length();i++){
            char c =s1.charAt(i);
            System.out.println(c+" "+(int)c);
        }
        System.out.println();
        System.out.println();


        //uppercase of a string
        String s2="One And Only";
        for(int i = 0;i<s2.length();i++){
        char c = s2.charAt(i);
        if(Character.isUpperCase(c))
            System.out.println(c);
        }
        System.out.println();
        System.out.println();


        //Count of uppercase characters in a string 

        String s3 = "GReater HYDERABAD";
        int count=0;
        for(int i = 0;i<s3.length();i++){
       char c = s3.charAt(i);
       if(Character.isUpperCase(c))
        count++;
        }
        System.out.println(count +" no.of Uppercase chars");

 

    }

}