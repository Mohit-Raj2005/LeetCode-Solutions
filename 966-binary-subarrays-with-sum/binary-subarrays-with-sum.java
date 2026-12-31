// Dry run again and revise again

class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int prefixSum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        map.put(0,1);
        for(int i = 0; i < nums.length; i++){
            prefixSum += nums[i];
            int removePrevPrefixSum = prefixSum - goal;
            if(map.containsKey(removePrevPrefixSum)){
                count += map.get(removePrevPrefixSum);
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }
}