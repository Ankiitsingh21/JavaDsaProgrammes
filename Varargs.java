public class Varargs {
    public static void main(String[] args) {
        // Calling the printNumbers method with different numbers of arguments
        printNumbers(1, 2, 3);       // Passing three arguments
        printNumbers(10, 20);        // Passing two arguments
        printNumbers(100);           // Passing one argument
        printNumbers(23,45);
        printNumbers();              // Passing no arguments
    }

    // A method that accepts a variable number of integer arguments
    public static void printNumbers(int... numbers) {
    
        System.out.print("Numbers: ");
        // Loop through the varargs array and print each number
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println(); // Print a newline
    }
}