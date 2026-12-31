class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0 ;
        int right=nums.length-1;
        while (left<right){
            if(nums[left]%2==1 && nums[right]%2==0){
                //swap
                int x = nums[left];
                nums[left]=nums[right];
                nums[right]=x;
            }
            // if left is even then left++
            if(nums[left]%2==0) left++;

            //if right is odd then right--
            if(nums[right]%2==1) right--;
        }
        return nums;
        
    }
}