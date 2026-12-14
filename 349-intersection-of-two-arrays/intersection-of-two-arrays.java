class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int length1 = nums1.length;
        int length2 = nums2.length;
        HashSet<Integer> ans = new HashSet<>();
        HashSet<Integer> set1 = new HashSet<>();
        if (length1 > length2) {
            for (int i = 0; i < length1; i++) {
                set1.add(nums1[i]);
            }
            for (int i = 0; i < length2; i++) {
                if (set1.contains(nums2[i])) {
                    ans.add(nums2[i]);
                }
            }
        } else {
            for (int i = 0; i < length2; i++) {
                set1.add(nums2[i]);
            }
            for (int i = 0; i < length1; i++) {
                if (set1.contains(nums1[i])) {
                    ans.add(nums1[i]);
                }
            }
        }
        int[] answer = new int[ans.size()];
        int i = 0;
        for(Integer num:ans){
            answer[i++] = num;
        }
        return answer;
    }
}

//1. getting longest array 
//2. putting all the elements of longer array in set1
//3. accessing each elements of shorter array and checking if it is in set1 of longer array
//4. if the element of the shorter array is in the set1 then adding that element to the hashset ans
//5. then adding each element of ans hashset into an answer array and returning it