class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        // Arrays.sort(nums);
        List<Integer> duplicates = new ArrayList<>();
        HashSet<Integer> added = new HashSet<>();
        HashMap<Integer, Integer> duplicateMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            duplicateMap.put(nums[i], duplicateMap.getOrDefault(nums[i], 0) + 1);
        }
        for(int i = 0; i < nums.length; i++){
            if(duplicateMap.get(nums[i]) > 1 && (added.add(nums[i]))){
                duplicates.add(nums[i]);
            }
        }
        return duplicates;
    }
}


// we are adding a extra hashset and in this condition 
//if(duplicateMap.get(nums[i]) > 1 && (added.add(nums[i]))) we are checking if the element is appearing more than once and if it can be added in the hashset "added", if it is getting added i.e, it is unique so we can add it into our duplicates arrayList also 
// and if it is not getting added it means that the hashset already contains it so we dont need to add it to the duplicates arraylist 