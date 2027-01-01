class Solution {
    public int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int ans = 0;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                start = mid + 1;
                ans = start;
            } else {
                end = mid - 1;
            }
        }
        if(ans <= 0){
            return 0; 
        }
        else{
            return ans;
        }
    }
}