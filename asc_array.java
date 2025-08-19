import java.util.Scanner;
class asc_array
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of array:");
    int size=sc.nextInt();
 
    int arr[]=new int[size];
    
    for(int i=0;i<size;i++)
    {
       System.out.println("enter the element of an array:");
       arr[i]=sc.nextInt();
    }

    System.out.println("Array in ascending order:");
    for(int i=0;i<size;i++)
    {
       for(int j=i+1;j<size;j++)
       {
           if(arr[i]>arr[j])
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