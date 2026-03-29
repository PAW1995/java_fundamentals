package bites.examples;

public class FizzBuzz {
    public String play(Integer value) {

        if ((value % 3 == 0) && (value % 5 == 0)) {
            return "FizzBuzz";
        }
        else if(value % 3 == 0) {
            return "Fizz";
        }
        else if (value % 5 == 0) {
            return "Buzz";
        }
        else {
            return value.toString();
        }
    }

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();
//        for(Integer i=1; i < 16; i++) {
//            System.out.println(fizzBuzz.play(i));
//        }
        Integer i=1;
        while (i < 16) {
            System.out.println(fizzBuzz.play(i));
            i++;
        }
    }
}
