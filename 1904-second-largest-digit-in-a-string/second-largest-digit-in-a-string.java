class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int digit = Character.getNumericValue(current);
            if(digit <= 9 && digit >= 0){
                set.add(digit);
            }
        }
        if(set.size() < 2){
            return -1;
        }
        int[] distinctDigits = new int[set.size()];
        int k = 0;
        for(int digit : set){
            distinctDigits[k] = digit;
            k++;
        }
        return distinctDigits[distinctDigits.length - 2];
    }
}


// we can use Character.isDigit() function which can make our solution more efficient 