class InvalidAgeException extends RuntimeException {
    private int age;

    public InvalidAgeException(String message, int age) {
        super(message);
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class CustomExceptions {
    public static void main(String[] args) {
    //    try{
            checkEligibility(-5);
    //    } catch(InvalidAgeException e) {
    //         System.out.println("Error: " + e.getMessage());
    //         System.out.println("Invalid age provided: " + e.getAge());
    //     }
        System.out.println("Program ends");
    }

    private static void checkEligibility(int age) {
        if (age <= 0) {
            throw new InvalidAgeException("Age cannot be negative", age);
        }
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        }
    }
}
