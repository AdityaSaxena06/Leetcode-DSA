class Solution {

    public int sumOfDigits(int n) {
        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }

        return sum;
    }

    public boolean isHappy(int n) {

        while (n != 1 && n != 58) {
            n = sumOfDigits(n);
        }

        return n == 1;
    }
}