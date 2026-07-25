package FunctionalInterfacewithLambdaExpression;


@FunctionalInterface
interface I1 
{
    public int addition(int a, int b);	
}

public class FunctionalInerfacewitLambda {

	public static void main(String[] args) {
		
         I1 ref = (int a,int b)-> a+b;
         int result = ref.addition(10, 10);    
         System.out.println(result);
	}

}
