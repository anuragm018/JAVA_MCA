import java.util.*;
class RevNum{
    int rev =0;
    int n;
    while(n!=0){
        rev = rev *10 + n % 10;
        n/=10;
      }
    public static void(String arr[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int num = scnextINt();

