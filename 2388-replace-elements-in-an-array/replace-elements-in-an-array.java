class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // int[] ans = new int[nums.length];
        HashMap<Integer, Integer> map = new HashMap<>();
        // ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
            // System.out.println(map.get(nums[i]));
        }
        // for(int i = 0; i < ans.length; i++){
        //     list.add(nums[i]);
        // }
        for(int i = 0; i < operations.length; i++){
            // list.set(list.indexOf(operations[i][0]),operations[i][1]);
            nums[map.get(operations[i][0])] = operations[i][1];
            map.put(operations[i][1],map.get(operations[i][0]));
        }
        // for(int i = 0; i < list.size(); i++){
        //     ans[i] = list.get(i);
        // }
        return nums;
        // return ans;
       
    }
}

// previous we were solving with the use of list but we are just adding elements and its index of the nums 
//array in the hashmap and then we are getting the index of the element of nums present in both the arrays and then replacing it with the operations[i][1] and at the same time updating the hashmap's new entry and its index from where it got replaced so that if replacement operations is performed multiple times as in the 2nd testcase 