package FunctionalInterfacewithLambdaExpression;


@FunctionalInterface
interface I3 
{
	public int findStringLength(String str);
}

public class FunctionalInerfacewitLambdaEx1 {

	public static void main(String[] args) {
		
		I3 ref = (String str)-> str.length();
	    int result = ref.findStringLength("BasithShifana");
	    System.out.println(result);
		
	}

}
