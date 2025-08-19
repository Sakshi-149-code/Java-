class armstrong_no
{
  public static void main(String[] args)
  {
    int number=153;
    int original_no,remainder,result=0;
    original_no=number;
    while(original_no!=0)
    {
        remainder=number%10;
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
      