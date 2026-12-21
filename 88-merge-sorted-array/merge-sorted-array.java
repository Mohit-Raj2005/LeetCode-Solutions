class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0; 
        int j = 0;
        int k = 0;
        int[] num1copy = new int[m];
        for(int l = 0; l < m; l++){
            num1copy[l] = nums1[l];
        }
        while(i < m && j < n){
            if(num1copy[i] < nums2[j]){
                nums1[k] = num1copy[i];
                i++;
                k++;
            }
            else{
                nums1[k] = nums2[j];
                j++;
                k++;
            }
        }

        while(i < m && n >= 0){
            nums1[k] = num1copy[i];
            i++;
            k++;
        }

        while(j < n && m >= 0){
            nums1[k] = nums2[j];
            j++;
            k++;
        }

        

    }
}

// dry run again 