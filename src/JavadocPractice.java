public class JavadocPractice {

    // ------------------------------------------------------------
    // TODO: Write a class-level Javadoc comment here.
    // Describe the purpose of this class in 1–2 sentences.
    /*
    * The purpose of this javadoc is to practice how to do javadocs
    * This is in preparation for our final project.
     */
    // ------------------------------------------------------------


    /**
     * TODO: Write a full Javadoc block for this method.
     * This is your program's entry point. It will print a welcome message
     * then, it will initialize simple calculations and pass in number respectively
     * It will use @param in 3 separate command line arg, printing out the result
     */
    public static void main(String[] args) {
        printWelcome();
        int result = add(4, 9);
        System.out.println("4 + 9 = " + result);
        System.out.println("Is 10 even? " + isEven(10));
        System.out.println("Max of 3 and 7 is " + max(3, 7));
    }


    /**
     * TODO: Write the full Javadoc block for this method.
     * It adds 2 integers, returning the final result
     * @param a is the first integer
     * @param b is the second integer
     * @return a + b
     */
    public static int add(int a, int b) {
        return a + b;
    }


    /**
     * TODO: Write the full Javadoc block for this method.
     * Checks in a given number is true
     * @param value is a random integer value
     * @return true or false based on if it is divisible by 2
     */
    public static boolean isEven(int value) {
        return value % 2 == 0;
    }


    /**
     * TODO: Write the full Javadoc block for this method.
     * This method takes no parameters and does not return anything.
     * This method also does not return anything, it is a void method
     * It prints out Welcome to Javadoc practice file
     */
    public static void printWelcome() {
        System.out.println("Welcome to the Javadoc practice file.");
    }


    /**
     * TODO: Write the full Javadoc block for this method.
     * Returns the largest of the 2 integers
     * @param x is the first integer
     * @param y is the second integer
     * @return the greatest integer
     */
    public static int max(int x, int y) {
        return (x > y) ? x : y;
    }
}


