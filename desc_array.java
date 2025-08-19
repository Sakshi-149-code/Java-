import java.util.Scanner;
class desc_array
{
  public static void main(String[] args)
  {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the size of an array:");
     int size=sc.nextInt();
     
     int arr[]=new int[size];
 
     for(int i=0;i<size;i++)
     {
       System.out.println("enter element of the array:");
       arr[i]=sc.nextInt();
     }
     
     System.out.println("Array in descending order:");
     for(int i=0;i<size;i++)
     {
         for(int j=i+1;j<size;j++)
         {
             if(arr[i]<arr[j])
             {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
             }
          }
      System.out.println(arr[i]);
     }
  }
}