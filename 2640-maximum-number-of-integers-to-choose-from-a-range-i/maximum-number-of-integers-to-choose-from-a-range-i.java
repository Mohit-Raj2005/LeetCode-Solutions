class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        int count = 0;
        for(int i = 0; i < banned.length; i++){
            if(banned[i] <= n){
                set.add(banned[i]);
            }
        }
        for(int i = 1; i <= n; i++){
            if(((ans + i) <= maxSum ) && (set.contains(i) == false)){
                ans += i;
                count++;
            }
            else{
                continue;
            }
        }
        // return ans;
        return count;
    }
}