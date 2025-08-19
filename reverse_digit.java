class reverse_digit
{
  public static void main(String[] args)
  {
      int num=4321;
      int rev=0;
      while(num!=0)
      {
         int digit=num%10;
         rev=rev*10+digit;
         num/=10;
      }
      System.out.println("Reverse Digit:"+rev);
  }
}