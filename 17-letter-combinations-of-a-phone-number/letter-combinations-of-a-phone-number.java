class Solution {
    static void solve(String digits, String[] mapping, StringBuilder output, List<String> answer, int index){
        // base case
        if(index >= digits.length()){
            answer.add(output.toString());
            return;
        }
        int current = Character.getNumericValue(digits.charAt(index));
        // System.out.println(current);
        String currentStr = mapping[current];
        for(int i = 0; i < mapping[current].length(); i++){
            output.append(currentStr.charAt(i));
            solve(digits, mapping, output, answer, index + 1);
            output.deleteCharAt(output.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> answer = new ArrayList<>();
        int index = 0;
        String[] mapping = {"", "", "abc", "def", "ghi", "jkl","mno","pqrs","tuv", "wxyz"};
        StringBuilder output = new StringBuilder();
        solve(digits, mapping, output, answer, index);
        return answer;
    }
}