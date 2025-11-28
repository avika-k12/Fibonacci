public class Fibonacci {
    public static int fibonnacci(int n) {
        if (n<=1){ //Base case 1
            return n;
        }
        else {
            int a = fibonnacci(n-1) + fibonnacci(n-2); //Adding previous two terms and storing it as a
            System.out.println("a = " + a); //Printing each term with the string before it
            return a;
        }
    }

    public static void main(String[] args){
        int number = 10; //Which position of fibonacci sequence you want to find
        int result = fibonnacci(number); //Storing that number in result
        System.out.println("Fibonacci number at position " + number + " is " + result); //Final output
    }
}
