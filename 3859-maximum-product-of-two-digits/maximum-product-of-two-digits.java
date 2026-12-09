class Solution {
    public int maxProduct(int n) {
        int temp = n;
        String num = Integer.toString(n);
        int[] arrayNum = new int[num.length()];
        int i = 0;
        while (temp > 0 && i < num.length()) {
            int lastDigit = temp % 10;
            arrayNum[i++] = lastDigit;
            temp /= 10;
        }
        Arrays.sort(arrayNum);
        int max = arrayNum[arrayNum.length - 1] * arrayNum[arrayNum.length - 2];
        return max;
    }
}