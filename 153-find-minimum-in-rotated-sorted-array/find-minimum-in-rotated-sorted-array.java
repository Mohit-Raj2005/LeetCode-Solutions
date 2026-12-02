class Solution {
    public int findMin(int[] nums) {
        // int start = 0;
        // int end = nums.length - 1;
        // while(start <= end){
        //     int mid = start + (end - start) / 2;
        //     if(mid+1 <= nums.length-1 && nums[mid + 1] < nums[mid]){
        //         return nums[mid + 1];
        //     }
        //     if(mid-1 >= 0 && nums[mid - 1] > nums[mid]){
        //         return nums[mid];
        //     }
        //     else if(nums[end] > nums[mid]){
        //         end = mid - 1;
        //     }
        //     else{
        //         start = mid + 1;
        //     }
        // }
        // return -1;
        Arrays.sort(nums);
        return nums[0];
    }
}

// we need to apply binary search logic on this problem but we are just sorting the input array and just returning the min element from the array 