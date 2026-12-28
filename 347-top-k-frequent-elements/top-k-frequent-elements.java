class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> frequencyMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i], 0) + 1);  // frequency of each element in the nums
        }
        ArrayList<Integer> keys = new ArrayList<>(frequencyMap.keySet());     // get all the keys of the map
        Collections.sort(keys, (a, b) -> Integer.compare(frequencyMap.get(a), frequencyMap.get(b)));    // sort the keys based on their value in frequencyMap in increasing order
        int[] answer = new int[k];
        for(int i = 0; i < k; i++){
            answer[i] = keys.get(keys.size() - i -1);   // getting top k elements from the last 
        }
        return answer;
    }
}