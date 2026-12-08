class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefixSum = new long[nums.length];
        long totalSum = 0;
        for(int i = 0; i < nums.length; i++){
            totalSum += nums[i];
            prefixSum[i] = totalSum;
        }
        long minimum_average= Integer.MAX_VALUE;
        int index_min_avg= -1;
        for(int i = 0; i < nums.length; i++){
            // int avg = Math.abs((prefixSum[i] / (i+1)) - ((totalSum - prefixSum[i])/( nums.length - i + 1)));
            int rightCount = nums.length - 1 - i;
            int leftCount = i + 1;
            long leftSum = prefixSum[i];
            long rightSum = totalSum - leftSum;
            long rightAvg = 0;
            if(rightCount != 0){
                rightAvg = rightSum / rightCount;
            }
            
            long avg = Math.abs(leftSum / leftCount - rightAvg);
            
            if(avg < minimum_average){
                index_min_avg= i;
                minimum_average= avg;
                
            }
        }
        return index_min_avg;
    }
}


// we are using long so that when the array is 10^5 lenght, the avg and the sum do not overflow
