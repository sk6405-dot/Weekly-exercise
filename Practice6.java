import java.util.Scanner;

class Practice6{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the Temperature in Celsius:");
		double celsius = input.nextDouble();
		
		double fahrenheit = (celsius*1.4) + 32;
		System.out.println("The " + celsius + " celsius is " + fahrenheit + " fahrenheit." );
	}
}
		