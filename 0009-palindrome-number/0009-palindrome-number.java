class Solution {
    public boolean isPalindrome(int x) {
        String s =String.valueOf(x);
        //Convert to string
        int n = s.length();
        //Store the string length to int n

        for(int i=0;i<n/2;i++){
            // We check whether the elements at the same distance form
            //beginning and from ending are same, if not we return false
            if (s.charAt(i) != s.charAt(n-i-1)) return false;

    
        }
        //if no flaws are found we return true
        return true;
        
    }
}