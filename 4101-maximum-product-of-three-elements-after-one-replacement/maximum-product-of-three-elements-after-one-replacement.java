class Solution {
    public long maxProduct(int[] nums) {
        for(int i = 0; i< nums.length; i++){
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        long ans = ((long)nums[nums.length - 1] * nums[nums.length - 2] ) * 100000L;

        // return 1L * nums[nums.length -1] * nums[nums.length - 2] * 100000L;
        
        
     return ans;
      
    }
}

// this is the answer and we need the first operand to be in long data type so both the return statements would work and the commented one also 