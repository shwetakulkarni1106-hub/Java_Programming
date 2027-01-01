public class factorial{
public static void main(String[] args)
{
    int num=5;
    int fact=1;
    
    for(num=5;num>=1;num--)
    {
        fact=fact*num;
    }
        System.out.println("Factorial: "+fact);
}
}
