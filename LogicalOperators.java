package Task1;

public class LogicalOperators {

	public static void main(String[] args) {
		// Check if age is greater than 18 and marks are greater than 35.
        int age = 20;
        int marks = 40;

        System.out.println(age > 18 && marks > 35);

        //Check if a number is greater than 10 and less than 50.
        int num = 25;

        System.out.println(num > 10 && num < 50);

        //Check if a student has an ID card and a hall ticket.
        boolean hasIdCard = true;
        boolean hasHallTicket = true;

        System.out.println(hasIdCard && hasHallTicket);

        //Check if a number is even or divisible by 5.
        int nam = 20;

        System.out.println(nam % 2 == 0 || nam % 5 == 0);

        //Check if a person is a student or a teacher.
        boolean isStudent = false;
        boolean isTeacher = true;

        System.out.println(isStudent || isTeacher);

        //Check if a user enters the correct username and password.
        String username = "admin";
        String password = "1234";

        System.out.println(
                username.equals("admin") &&
                        password.equals("1234")
        );
        //Check if a day is Saturday or Sunday.
        String day = "Sunday";

        System.out.println(
                day.equals("Saturday") ||
                        day.equals("Sunday")
        );

        //Check if a number is positive and even.
        int nem = 8;

        System.out.println(nem > 0 && nem % 2 == 0);

        //Check if a condition is not true using !.
        boolean isLoggedIn = false;

        System.out.println(!isLoggedIn);

        //Check if a person can enter with a ticket or a pass.
        boolean hasTicket = false;
        boolean hasPass = true;

        System.out.println(hasTicket || hasPass);

	}

}
