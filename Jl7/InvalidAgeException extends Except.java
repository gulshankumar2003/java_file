class InvalidAgeException extends Exception {
     InvalidAgeException(String message) {
         super(message);
    }
}

class AgeExceptionDemo {

    public static void main(String[] args) {
         int age = 15;
         try {
             if (age < 18)
                 throw new InvalidAgeException("Age must be 18+");
                 System.out.println("Valid Age");
                } catch (InvalidAgeException e) {
                     System.out.println("Caught: " + e.getMessage());
            }
    }
}