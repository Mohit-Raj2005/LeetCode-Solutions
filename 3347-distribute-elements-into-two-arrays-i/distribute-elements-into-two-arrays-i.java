class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        int[] result = new int[n];
        int track1 = nums[0];
        int track2 = nums[1];
        arr1.add(track1);
        arr2.add(track2);
        for(int i = 2; i < n; i++){
            if(track1 > track2){
                arr1.add(nums[i]);
                track1 = nums[i];
            }
            else{
                arr2.add(nums[i]);
                track2 = nums[i];
            }
        }
        int k = 0;
        for(int i = 0; i < arr1.size(); i++){
            result[k] = arr1.get(i);
            k++;
        }
        for(int j = 0; j < arr2.size(); j++){
            result[k] = arr2.get(j);
            k++;
        }

        return result;
    }
}