class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        int n=s.length();

        int left=0;
        int right=n-1;

        while (left<right){
            char a=s.charAt(left);
            char b=s.charAt(right);

            if ((a<'a' || a>'z') && (a<'0' || a>'9')){
                left++;
                continue;
            }
            if ((b<'a' || b>'z') && (b<'0' || b>'9')){
                right--;
                continue;
            }
            if(a!=b) return false;
            left++;
            right--;
        }
        return true;        
    }
}