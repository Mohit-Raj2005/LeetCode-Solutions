class Solution {
    public int[] separateDigits(int[] nums) {
      ArrayList<Integer> answer = new ArrayList<>();
      for(int i =0; i<nums.length ; i++){
        int temp = nums[i];
        String tempStr = Integer.toString(temp);
        System.out.println(tempStr);
        for(int j = 0; j < tempStr.length(); j++){
            answer.add((int)tempStr.charAt(j) - '0');
        }
      } 
      int[] arr = new int[answer.size()];
      for(int i = 0; i < arr.length; i++){
        arr[i] = answer.get(i);
      } 
      return arr;
    }
}