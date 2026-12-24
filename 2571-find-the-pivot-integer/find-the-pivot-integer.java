class Solution {
    public int pivotInteger(int n) {
        int totalSum = 0;
        for(int i = 1; i <= n; i++){
            totalSum += i;
        }
        System.out.println(totalSum);
        int prefixSum = 0;
        int ans = -1;
        for(int i = 1; i <= n; i++){
            prefixSum += i;
            if((totalSum - prefixSum + i) == prefixSum){        //we have prefixSum of elements from 1 to i(inclusive) and we have (totalSum - prefixSum) (which do not have ith element added) so we add i
                ans = i;
                break;
            }
            
        }
        return ans;
    }
}

// we need to include the pivot in the sum of both sides so in the prefixSum, it is already included 
// and in the total - prefixSum , it is not included so we include ith element also