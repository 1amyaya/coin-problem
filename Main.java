import java.util.Scanner;
public class Main
{
    
    
    public static void main(String[] args)
    {
        Scanner inputter = new Scanner(System.in);
        
        
        //inputs
        System.out.println("say how much money you have");
        int value = inputter.nextInt();
        
        //initialization
        int ones = 1; int threes = 3; int fours = 4;
        int[] array = new int[value + 1];
        array[0] = 1;

        
        
        int[] minCoins = new int[value + 1];
        minCoins[0]=0;
        minCoins[1]=1;

        int[] other = new int[value + 1];

        
        
        boolean tf1 = false;
        boolean tf2 = false;
        boolean tf3 = false;
        
    
        int sum = 0;
        for (int i = 0 ; i<array.length ; i++ ){
            
            
            sum = array[i];
            
            tf1 = (i-1 >= 0);
            tf2 = (i-3 >= 0);
            tf3 = (i-4 >= 0);
            
            
            
            if (tf1)
            {
                array[i] += array[i-1];
                sum += array[i-1];
                
                
                minCoins[i] = minCoins[i-1]+1;
                other[i]=1;
            } 
            if (tf2)
            {
                array[i] += array[i-3];
                sum += array[i-3];

                if (minCoins[i-3]+1<= minCoins[i])
                {
                    minCoins[i] = minCoins[i-3]+1;
                    other[i]=3;
                    
                }



            } 
            if (tf3)
            {
                array[i] += array[i-4];
                sum += array[i-4];

                if (minCoins[i-4]+1<= minCoins[i])
                {
                    minCoins[i] = minCoins[i-4]+1;
                    other[i]=4;
                    
                }


            } 
            
            
            
            
            array[i]=sum;
        }    
        System.out.print("these are the number of combinations not permutations: ");
        System.out.println(array[array.length-1]);
        
        System.out.print("this is the minimum number of coins: ");
        System.out.println(minCoins[minCoins.length-1]);
    
    
        //final stretch
        System.out.println("and this is the coins: ");
        for (int i=minCoins.length-1 ; i>0 ; i=i){
            System.out.print(other[i]+" ");
            i-=other[i];
        }



    }
    
}
