import java.util.*;
  class sum {
      public static void main (String arr[]){
          Scanner sc = new Scanner (System.in);
           System.out.println("enter the limit");
            int sum =0;
            int limit = sc.nextInt();
             for(int i=0;i<= limit;i++){
                 sum = sum+i;
            }

         System.out.println (+ sum);
      }
  }

