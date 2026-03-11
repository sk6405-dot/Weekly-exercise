import java.util.Scanner;

class Practice4{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the first number:");
		int number1 = input.nextInt();
		System.out.println("Enter the second number:");
		int number2 = input.nextInt();
		
		int add = number1 + number2;
		int sub = number1-number2;
		int div = number1/number2;
		int mult = number1*number2;
		System.out.println(" The addition, subtraction, multiplication, and division value of 2 numbers" + number1 + " and " + number2 + " is " + add + ", " + sub + ", " + mult + ",and " + div);
	}
}
		