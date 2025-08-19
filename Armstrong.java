class Armstrong
{
  public static void main(String[] args)
  {
     int number=370,original_no,remainder,result=0;
     original_no=number;
 
     while(original_no!=0)
     {
       remainder=original_no%10;
       result+=Math.pow(remainder,3);
       original_no/=10;
     }
     if(result==number)
     {
        System.out.println("It is armstrong number");
     }
     else
     {
        System.out.println("It is not armstrong number");
     }
  }
}

       
       