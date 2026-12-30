class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> prefixSumFreq = new HashMap<>();
        int currentPrefixSum = 0;    // for calculating the running current prefix sum
        int countSubarray = 0;        // count the subarrays that have sum = k
        prefixSumFreq.put(0, 1);     // handling the case when the subarray start from 0


        for(int i = 0; i < nums.length; i++){
            currentPrefixSum += nums[i];                      //calculating the running prefix sum till current index

            int prevPrefixSumRemove = currentPrefixSum - k; // previousPrefix that if we remove will get k from that index till the current index

            if(prefixSumFreq.containsKey(prevPrefixSumRemove)){         // checking if the preixSumFreqMap actually contains the prevPrefixSumRemove
                countSubarray += prefixSumFreq.get(prevPrefixSumRemove);   // if present then we can add frequency to its count
            }
            prefixSumFreq.put(currentPrefixSum, prefixSumFreq.getOrDefault(currentPrefixSum, 0) + 1); 
            // updating the currentPrefixSum to the map with its freq for checking further subarrays
        }
        return countSubarray;
    }
}