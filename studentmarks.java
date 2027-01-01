public class studentmarks{
public static void main(String[] args)
{
    int sub1=80;
    int sub2=90;
    int sub3=95;
    int sub4=85;
    
    float total=sub1+sub2+sub3+sub4;
    float average=total/4.0f;
    
    System.out.println("Total: "+total);
    System.out.println("Average: "+average);
    
    
    if(average>=90)
    {
        System.out.println("A Grade");
    }
    else if(average>=80 && average<90)
    {
       System.out.println("B grade");
    }
    else if(average>=50 && average<80)
    {
       System.out.println("C grade");
    }
    else if(average>=35 && average<50)
    {
       System.out.println("D grade");
    }
    else if(average<35)
    {
       System.out.println("Fail");
    }
}
}
