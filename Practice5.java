import java.util.Scanner;

class Practice5{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the base:");
		double base = input.nextDouble();
		System.out.println("Enter the height:");
		double height = input.nextDouble();
		
		double area = 0.5*height*base;
		System.out.println("The area of the triangle with base " + base + " and height " + height + " is " + area);
	}
}
		