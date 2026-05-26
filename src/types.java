public class types {

    public static void main(String[] args) {
        // varibles: declaration and assignment

        // declaration
        int age;
        // trying to printage without assignment will produce an error
        // System.out.println(age); // error: variable age might not have been
        // initialized

        // assignment
        age = 25;
        System.out.println(age); // output: 25

        // declaration and assignment in one line
        String name = "John";
        System.out.println(name); // output: John

        // java is a statically typed language,
        // which means that you need to declare the type of a variable before using it.
        // The type of a variable determines what kind of data it can hold and what
        // operations can be performed on it.

        // primitive data types -> are the most basic data types in Java. They include:
        int myInt = 10; // integer
        double myDouble = 3.14; // floating-point number
        boolean myBoolean = true; // boolean
        char myChar = 'A'; // character

        // reference data types -> are more complex data types that can hold multiple
        // values or objects. They include:
        String myString = "Hello"; // string
        int[] myArray = { 1, 2, 3 }; // array

        // type casting
        double myDouble2 = 3.14;
        int myInt2 = (int) myDouble2; // explicit casting
        System.out.println(myDouble2);
        System.out.println(myInt2);
    }
}
