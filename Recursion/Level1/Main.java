/**
 * Level 1: Understanding Recursion.
 *
 * @author kabir Asamu
 */
public class Main {

    private static void countDown(int n){

        //The base case is wheb n is equal to or less than(to prevent negative numbers) 0
        if (n <= 0) {
            System.out.println(0);
            return;
        }

        //The simplest task is to print the number n
        System.out.println(n);

        //The recursive case is to call the function again with n - 1 for n greater than 0
        countDown(n-1);

    }

    public static void main(String[] args) {
        countDown(5);
    }
}
