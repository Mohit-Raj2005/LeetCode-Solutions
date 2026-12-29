// Revise for learning

class Solution {
    public int[] frequencySort(int[] nums) {
       HashMap<Integer, Integer> freq = new HashMap<>();
       for(int i = 0; i < nums.length; i++){
        freq.put(nums[i] , freq.getOrDefault(nums[i], 0) + 1);
       } 
       ArrayList<Integer> list = new ArrayList<>();
       for(int element: nums){
        list.add(element);
       }
       Collections.sort(list, Collections.reverseOrder());
        Collections.sort(list, (a,b) -> Integer.compare(freq.get(a), freq.get(b)));
        System.out.println(list);
        for(int i = 0; i < nums.length; i++){
            nums[i] = list.get(i);
        }
       return nums;
    }
}