class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n =nums.length;
        int i=0,j=0;
        int window = 0;
        int ans=Integer.MAX_VALUE;
        while(j<n){
            window +=nums[j];
            while ( window>=target){
                ans=Math.min(ans,j-i+1);
                window -=nums[i];
                i++;
            }
            j++;
        }
        return ans==Integer.MAX_VALUE ?0:ans;
        
    }
}