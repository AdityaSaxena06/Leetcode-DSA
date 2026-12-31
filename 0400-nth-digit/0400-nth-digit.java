
class Solution {
    public int findNthDigit(int n) {

        long digitLength = 1;
        long count = 9;
        long start = 1;

        // Find the number containing nth digit
        while (n > digitLength * count) {

            n -= digitLength * count;

            digitLength++;
            count *= 10;
            start *= 10;
        }

        // Find actual number
        long number = start + (n - 1) / digitLength;

        // Find digit position
        int index = (int)((n - 1) % digitLength);

        String num = String.valueOf(number);

        return num.charAt(index) - '0';
    }
}


        
    
