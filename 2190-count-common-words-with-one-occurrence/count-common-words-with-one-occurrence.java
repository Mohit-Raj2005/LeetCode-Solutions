class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        for(int i = 0; i < words1.length; i++){
            map1.put(words1[i], map1.getOrDefault(words1[i], 0) + 1);
        }
        for(int i = 0; i < words2.length; i++){
            map2.put(words2[i], map2.getOrDefault(words2[i], 0) + 1);
        }

        int count = 0;
        for(int arr1 = 0; arr1 < words1.length; arr1++){
            if(map1.get(words1[arr1]) == 1){
                if(map2.get(words1[arr1]) != null && map2.get(words1[arr1]) == 1){
                    count++;
                }
            }
            else{
                continue;
            }
        }
        return count;
    }
}