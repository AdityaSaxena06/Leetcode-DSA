class Solution {
    public int mahak (int[] nums, int target,int left, int right){

        if(right<left) return -1;
      
        int mid=(left+right)/2;

        if(nums[mid]==target) return mid;
        if(nums[mid]>target) return mahak (nums,target,left,mid-1);
        else return mahak (nums,target,mid+1,right);


    }
    public int search(int[] nums, int target) {
        return mahak(nums,target,0,nums.length-1);
        
    }
}