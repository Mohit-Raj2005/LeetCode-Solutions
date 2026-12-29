class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0) + 1);
        }
        List<Character> str = new ArrayList<>(freq.keySet());
        Collections.sort(str, (a,b) -> Integer.compare(freq.get(b), freq.get(a)));
        String ans = "";
        for(int i = 0; i < str.size() ; i++){
            String current = str.get(i).toString();
            int currentFreq = freq.get(str.get(i));
            ans = ans + current.repeat(currentFreq);
        }
        return ans;
    }
}

// learn repeat function in which we can repeat any string any number of times but string.repeat(n) n as argument 