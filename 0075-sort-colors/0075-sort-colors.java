class Solution {
    public void sortColors(int[] nums) {
        int zero=0;
        int one=0;
        int two=0;

        for (int x:nums){
            if(x==0) zero++;
            else if (x==1) one++;
            else two++;
        }
        
        int write = 0;
        for (int i=1;i<=zero;i++) nums[write++]=0;
        for (int i=1;i<=one;i++) nums[write++]=1;
        for (int i=1;i<=two;i++) nums[write++]=2;
    }
}