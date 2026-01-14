package chapter13;

public class GenericValueMain03 {
	public static void main(String[] args) {

		GenericValue<Object> v1 = new GenericValue<Object>();
		v1.setValue("100");
		System.out.println(v1.getValue());
		
		
		// GenericValue<Character>  = new GenericValue<Character>();
		v1.setValue('A');
		System.out.println(v1.getValue());

		
		//GenericValue<Integer>  = new GenericValue<Integer>();
		v1.setValue(100);
		System.out.println(v1.getValue());

		
		//GenericValue<Double>  = new GenericValue<Double>();
		v1.setValue(3.141592);
		System.out.println(v1.getValue());
	}
}
