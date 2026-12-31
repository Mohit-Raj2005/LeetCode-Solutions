class Solution {
    public int findCenter(int[][] edges) {
        int[] edge1 = edges[0];
        int[] edge2 = edges[1];
        int edge = 0;
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                if(edge1[i] == edge2[j]){
                    edge = edge2[j];
                }
            }
        }
        return edge;
    }
}