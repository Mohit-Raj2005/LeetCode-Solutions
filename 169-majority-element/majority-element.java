class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int majorityFreq = Integer.MIN_VALUE;
        int majority = 0;
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i] , map.getOrDefault(nums[i], 0) + 1);
        }
        for(int i = 0; i < nums.length; i++){
            if(map.get(nums[i]) > majorityFreq){
                majorityFreq = map.get(nums[i]);
                majority = nums[i];
            }
        }
        return majority;
    }
}