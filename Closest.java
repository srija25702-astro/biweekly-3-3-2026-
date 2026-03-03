import java.util.*;
class Closest{
    public static void main(String args[]){
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the number of element: ");
       int n=sc.nextInt();
       System.out.println("Enter the target number:");
       int target=sc.nextInt();
       System.out.println("Enter the elements:");
       int arr[]=new int [n];
       for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
       }
       int min=Integer.MAX_VALUE;
       int sum=0;
       int min_sum=0;
         for(int stay=0;stay<n;stay++){
           for(int first=stay+1;first<n;first++){
              int end=n-1;
              while(end>first){
                 sum=arr[stay]+arr[first]+arr[end];
                 System.out.println(arr[stay]);
                 System.out.println(arr[first]);
                 System.out.println(arr[end]);
                 if(min>Math.abs(sum-target)){
                       min=Math.abs(sum-target);
                       min_sum=sum;
                  }
                  end--;         
              }
           }
       }
       System.out.println(min_sum);       
    }
}