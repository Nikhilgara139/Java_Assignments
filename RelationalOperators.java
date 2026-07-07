package Task1;

public class RelationalOperators {

	public static void main(String[] args) {
		  //Check whether two numbers are equal.
        int a=10, b=20;
        boolean isequal= a==b;
        System.out.println("Is two no are euqal = "+ isequal);

        //Check whether two numbers are not equal.
        boolean notequal= a!=b;
        System.out.println("Is two are not equal =" +notequal);

        //Check whether one number is less than another.
        boolean islessthan = a<b;
        System.out.println("whether one number is less than another = " +islessthan);

        //Check whether a student is eligible to vote (age ≥ 18).
        int studentage=20;
        boolean eligiblevote=studentage>=18;
        System.out.println("student is eligible to vote =" +eligiblevote);

        //Check whether marks are greater than 35.

        int studentmark=25;
        boolean marksgreter=studentmark>35;
        System.out.println("Check whether marks are greater than 35 =" +marksgreter);

        //Check whether a number is greater than or equal to 100.
        int num=99;
        boolean nogreterthanorequal=num>=100;
        System.out.println("Check whether a number is greater than or equal to 100 =" +nogreterthanorequal);

        //Check whether a number is less than or equal to 50.
        int num1=59;
        boolean noislessthanoreuqal=num1<=50;
        System.out.println("Check whether a number is less than or equal to 50 =" + noislessthanoreuqal);

        //Check whether the entered password matches the stored password.
        int pass=123;
        int storedpass=136;
        boolean matchedstoredpass=pass==storedpass;
        System.out.println("Check whether the entered password matches the stored password =" +matchedstoredpass);

        //Check whether a person's height is greater than 150 cm.
        int personheight=165;
        boolean personheightisgreterthan=personheight>150;
        System.out.println("Check whether a person's height is greater than 150 cm =" +personheightisgreterthan);

	}

}
