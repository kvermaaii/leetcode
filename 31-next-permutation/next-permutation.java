class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                int minGreater = Integer.MAX_VALUE;
                int minGreaterInd = -1;

                // Scan the entire suffix to find the smallest element > nums[i]
                // Using <= keeps the rightmost index when duplicates tie
                for (int j = i + 1; j < n; j++) {
                    if (nums[j] > nums[i] && nums[j] <= minGreater) {
                        minGreater = nums[j];
                        minGreaterInd = j;
                    }
                }

                int temp = nums[i];
                nums[i] = nums[minGreaterInd];
                nums[minGreaterInd] = temp;

                Arrays.sort(nums, i + 1, n);
                return;
            }
        }
        Arrays.sort(nums);
    }
}