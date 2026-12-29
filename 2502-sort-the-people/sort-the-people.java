class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer, String> map= new HashMap<>();
        for(int i = 0; i < names.length; i++){
            map.put(heights[i],names[i]);
        }
        System.out.println(map);
        Arrays.sort(heights);
        for(int i = names.length - 1; i >= 0; i--){
            names[names.length - 1 - i] = map.get(heights[i]);
        }
        return names;
    }
}

// 1.in this problem we will create a hashmap of heights as key and names as values as keys must be unique 
// given heights are unique and names can be same
// 2. sort the heights in increasing order 
// 3. iterate the heights array from end to get the largest height first
// 4. then update the names array from starting with the values of heights from the map