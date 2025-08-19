import java.util.Scanner;
class avg_array
{
  public static void main(String[] args)
  {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the size of an array:");
     int size=sc.nextInt();
 
     int arr[]=new int[size];

     for(int i=0;i<size;i++)
     {
       System.out.println("Enter the element of an array:");
       arr[i]=sc.nextInt();
     }

     int sum=0;
     for(int i=0;i<size;i++)
     {
        sum+=arr[i];
     }
     System.out.println("Addition of the elemennt:"+sum);
     float avg=sum/size;
     
     System.out.println("Average of the array:"+avg);
 }
}