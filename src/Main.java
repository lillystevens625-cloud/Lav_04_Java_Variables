public class Main {
    public static void main(String[] args) {

        // ========== Integer Variables ==========
        int intOperandA = 10;
        int intOperandB = 4;
        int intSum;
        int intDifference;
        int intProduct;
        int intQuotient;
        int intModulo;

        intSum = intOperandA + intOperandB;
        intDifference = intOperandA - intOperandB;
        intProduct = intOperandA * intOperandB;
        intQuotient = intOperandA / intOperandB;
        intModulo = intOperandA % intOperandB;

        System.out.println("Integer Operations:");
        System.out.println(intOperandA + " + " + intOperandB + " = " + intSum);
        System.out.println(intOperandA + " - " + intOperandB + " = " + intDifference);
        System.out.println(intOperandA + " * " + intOperandB + " = " + intProduct);
        System.out.println(intOperandA + " / " + intOperandB + " = " + intQuotient);
        System.out.println(intOperandA + " % " + intOperandB + " = " + intModulo);
        System.out.println();

        // ========== Double Variables ==========
        double doubleOperandA = 3.5;
        double doubleOperandB = 2.0;
        double doubleSum, doubleDifference, doubleProduct, doubleQuotient;

        doubleSum = doubleOperandA + doubleOperandB;
        doubleDifference = doubleOperandA - doubleOperandB;
        doubleProduct = doubleOperandA * doubleOperandB;
        doubleQuotient = doubleOperandA / doubleOperandB;

        System.out.println("Double Operations:");
        System.out.println(doubleOperandA + " + " + doubleOperandB + " = " + doubleSum);
        System.out.println(doubleOperandA + " - " + doubleOperandB + " = " + doubleDifference);
        System.out.println(doubleOperandA + " * " + doubleOperandB + " = " + doubleProduct);
        System.out.println(doubleOperandA + " / " + doubleOperandB + " = " + doubleQuotient);
        System.out.println();

        // ========== Personal Variables ==========
        double myLunchCost = 12;
        int numKids = 0;
        boolean isItRaining = true;
        double gallonOfGasPrice = 2.99;
        int favoriteNumber = 11;
        double shoeSize = 7;
        String birthMonth = "July";
        String fullName = "Lilly Stevens";

        System.out.println("Personal Variables:");
        System.out.println("The cost of my lunch is: $" + myLunchCost);
        System.out.println("The number of kids in my family is: " + numKids);
        System.out.println("Is it raining? " + isItRaining);
        System.out.println("The price of a gallon of gas is: $" + gallonOfGasPrice);
        System.out.println("My favorite number is: " + favoriteNumber);
        System.out.println("My shoe size is: " + shoeSize);
        System.out.println("My birth month is: " + birthMonth);
        System.out.println("My full name is: " + fullName);
    }
}
