package Task1;

public class ArithmeticOperators {

	public static void main(String[] args) {
		 //Add two numbers.
        int a = 10, b = 20;
        int sum = a + b;
        System.out.println("Sum = " + sum);

        // //Subtract one number from another.
        int subtr = a-b;
        System.out.println("Subract = " + subtr);

        //Multiply two numbers
        int mullti =a*b;

        System.out.println("Multiply =" + mullti);

        //Divide two numbers
        int divide =a/b;
        System.out.println("Divide=" + divide);

        //find remainder
        int remainder = a % b;
        System.out.println("Remainder = " + remainder);

        //Calculate Total Marks of 3 Subjects
        int math = 80;
        int science = 75;
        int english = 90;

        int total = math + science + english;
        System.out.println("Total Marks = " + total);

        //Calculate the average of 3 numbers.
        int d = 10, e = 20, f = 40;
        float avg = (d + e + f) / 3f;
        System.out.println("Average = " + avg);

        //Find the area of a rectangle.
        int length = 10;
        int width = 5;
        int area = length * width;
        System.out.println("Area = " + area);

        //Calculate the total price of 2 products.
        int product1=100, product2=200;
        int totalprice=product1+product2;
        System.out.println("total price=" +totalprice);

        //Find the number of chocolates each student gets when chocolates are shared equally.
        int totalstudent=100;
        int totalchoc=500;
        int chockosharedequally=totalchoc/totalstudent;
        System.out.println("chocolate received by each student ="+ chockosharedequally);

	}

}
