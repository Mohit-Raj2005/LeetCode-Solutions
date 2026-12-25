class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int answer1 = 0;
        int answer2 = 0;
        ArrayList<Integer> nums1list = new ArrayList<>();
        ArrayList<Integer> nums2list = new ArrayList<>();
        for(int i = 0; i < nums1.length; i++){
            nums1list.add(nums1[i]);
        }
        for(int j = 0; j < nums2.length; j++){
            nums2list.add(nums2[j]);
        }
        for(int i = 0; i < nums1.length; i++){
            if(nums2list.contains(nums1[i])){
                answer1++;
            }
        }
        for(int j = 0; j < nums2.length; j++){
           if(nums1list.contains(nums2[j])){
            answer2++;
           }
        }
        int[] arr = {answer1,answer2};
        return arr;
    }
}