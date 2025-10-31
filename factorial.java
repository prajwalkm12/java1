public class factorial {
    public static void main(String[] args) {
        int i,j,count=1,fact=1;
        for(i=count;i>=1 && i<=10; i++)
        {
            fact=fact*count;
            j=count;
            System.out.print("fact of "+count+" is ");
            while(j>=1)
            {
                System.out.print(j--);
                if(j!=0)
                {
                    System.out.print("X");
                }
            }
            System.out.println("= "+fact);
            count++;
        }
    }
    
}
