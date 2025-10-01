package main.java.com.classwork.myproject1;

@FunctionalInterface
interface Calculator {
	void Calculate(int x, int y);
}
//

@FunctionalInterface
interface Greeting{
	String showMessage(String message);
}
public class ExampleWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator cal1 = (a, b) -> {
			System.out.println(a + b);
		};
		cal1.Calculate(1,3);
		
		Calculator cal2 = (a,b) -> {
			System.out.println(a-b);
		};
		cal2.Calculate(3, 1);
		//====================================
		Greeting gMorn = (m) -> {return m + "!";};
		Greeting birthday = (m) -> {return m + "!";};
		Greeting gEvening = (m) -> {return m + "!";};
		
		String text1 = gMorn.showMessage("Good Morning");
		String text2 = birthday.showMessage("Happy Birthday");
		String text3 = gEvening.showMessage("Good Evening");
		
		System.out.println(text1);
		System.out.println(text2);
		System.out.println(text3);
	}

}
