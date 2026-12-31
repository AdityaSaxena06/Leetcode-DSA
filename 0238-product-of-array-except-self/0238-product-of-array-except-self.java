class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        // Prefix product
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i];
        }

        // Suffix product
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i];
        }

        // Product except self
        for (int i = 0; i < n; i++) {
            int left = 1;
            int right = 1;

            if (i != 0)
                left = prefix[i - 1];

            if (i != n - 1)
                right = suffix[i + 1];

            nums[i] = left * right;
        }

        return nums;
    }
}