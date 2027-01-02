class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> answer = new ArrayList<>();
        HashMap<Integer, Integer> numMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            numMap.put(nums[i], numMap.getOrDefault(nums[i] , 0) + 1);
        }
        List<Integer> keys = new ArrayList<>(numMap.keySet());
        for(int i = 0; i < keys.size(); i++){
            if(numMap.get(keys.get(i)) > nums.length / 3){
                answer.add(keys.get(i));
            }
        }
        return answer;
    }
}