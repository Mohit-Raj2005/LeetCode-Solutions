class Solution {
    public int partitionArray(int[] nums, int k) {
        Arrays.sort(nums);
        int min = nums[0];
        int count = 0; // for counting the total number of subsequences
        for (int i = 1; i < nums.length; i++) {
            int currentElement = nums[i];  
            if (currentElement - min <= k) {
                continue; // including the currentElement in the and moving to the next element
            } else {
                count++;   // increasing the group count
                min = currentElement;   // starting a new group by setting the min = currentElement
            }
        }
        return count + 1;
    }
}

// we are sorting this array and then getting the minimum element 
// if the currentElement - min is less than or equal to k then we expand the subsequence length to the next element and include it in the subsequence 
// if currentElement - min > k then we increase the count and start a new group by setting the min = currentElement 
// and then finally we return count + 1