import java.util.*;
class Swaparr{
    public static void main(String arr[]){
      Scanner sc = new Scanner (System.in);
      int i,j,k,e;
      int Arr[]=new int[5];
      System.out.println("enter the array elements");
      for(i=0;i<=4;i++){
          Arr[i]= sc.nextInt();
      }

      k=Arr[0];
      e=Arr[4];
      Arr[0]=e;
      Arr[4]=k;
      for(j=0;j<=4;j++){
       System.out.print(" "+ Arr[j]);
      }
    }
}
