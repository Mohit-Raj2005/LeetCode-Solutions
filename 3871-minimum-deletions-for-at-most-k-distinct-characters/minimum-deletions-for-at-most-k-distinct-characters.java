class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++){
            int ch = s.charAt(i) - 97;
            count[ch] = count[ch] + 1;
        }
        Arrays.sort(count);
        int d = 0;
        for(int i = 0; i < 26; i++){
            if(count[i] > 0){
                d++;
            }
        }
        d = d - k;
        if(d <= 0){
            return 0;
        }
        else{
            int ans = 0;
            for(int i = 0; i <= 25 ; i++){
                if(count[i] != 0){
                    for(int j = 0; j < d; j++){
                        ans += count[i + j];
                    }
                    break;
                }
            }
            return ans;
        }
    }
}

// did exactly as the hints said and storing the frequency in a 26 length array representing each alphabet