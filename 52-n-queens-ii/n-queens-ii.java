class Solution {
    static boolean isSafeToPlace(int rowIndex, int colIndex, int[][] boards, int n){
        int row = rowIndex; 
        int col = colIndex;

        // left horizontal row
        while(col >= 0){
            if(boards[row][col] == 1){
                return false;
            }
            col--;
        }

        row = rowIndex;
        col = colIndex;
        // left upper diagonal 
        while(row >= 0 && col >= 0){
            if(boards[row][col] == 1){
                return false;
            }
            row--;
            col--;
        }

        row = rowIndex;
        col = colIndex;
        // left lower diagonal check
        while(col >=0 && row < n){
            if(boards[row][col] == 1){
                return false;
            }
            row++;
            col--;
        }

        return true;
    }
    static int solve(int[][] boards, int colIndex, int n){
        if(colIndex >= n){
            // answer++;
            return 1;
        }
        int ans = 0;
        for(int rowIndex = 0; rowIndex <n ; rowIndex++){
            if(isSafeToPlace(rowIndex, colIndex, boards, n)){
                boards[rowIndex][colIndex] = 1;
                ans = ans + solve(boards, colIndex + 1, n);
                boards[rowIndex][colIndex] = 0;
            }
        }
        return ans;
    }
    public int totalNQueens(int n) {
        
        int colIndex = 0;
        int[][] boards = new int[n][n];
        for(int i = 0; i < n ; i++){
            Arrays.fill(boards[i],0);
        }
        int answer = solve(boards, colIndex, n);
        return answer;

    }
}