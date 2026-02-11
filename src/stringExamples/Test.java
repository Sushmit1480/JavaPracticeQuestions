package stringExamples;

public class Test {

	public void testMethod(String s) {
		System.out.println("Object");
	}
	
	public void testMethod(Object o) {
		System.out.println("String");
	}
	
	public static void main(String[] args) {
		Test test = new Test();
		
		test.testMethod("Hello");
		test.testMethod(new Object());
		test.testMethod(null);
	}
}
