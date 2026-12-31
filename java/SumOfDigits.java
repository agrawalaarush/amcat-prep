// Sum of digits of a 3-digit number
// Idea: n % 10 gives the last digit, n / 10 removes it. Do this 3 times.
// Time: O(1), because the number of steps is fixed
public class SumOfDigits {
        public static void main(String[] args) {
        int digit = 583;
        int last = digit % 10;
        digit = digit / 10;
        int middle = digit % 10;
        digit = digit / 10;
        int first = digit % 10;
        int sum = first + middle + last;
        System.out.println(sum);
    }
    
}
