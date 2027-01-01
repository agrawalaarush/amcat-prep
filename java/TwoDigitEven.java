// Check if a number has 2 digits and is even
// Idea: n is 10 or more, n is below 100, and n % 2 is 0. All three joined with &&
// Time: O(1)

public class TwoDigitEven{
    public static void main(String args[]){
        int n = 25;
        boolean ans = n >= 10 && n < 100 && n % 2 == 0; 
        System.out.println(ans);
    }
}