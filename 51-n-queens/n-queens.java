class Solution {
    // function to check the left ,if attack happens 
    static boolean isSafeToPlace(int rowIndex, int colIndex, char[][] boards, int n){
        int row = rowIndex;
        int col = colIndex;

        // left horizontal row
        while(col >= 0){
            if(boards[row][col] == 'Q'){
                return false;
            }
            col--;
        }

        row = rowIndex;
        col = colIndex;

        // left upper diagonal
        while(row >=0 && col >= 0){
            if(boards[row][col] == 'Q'){
                return false;
            }
            row--;
            col--;
        }

        row = rowIndex;
        col = colIndex;
        // left lower diagonal
        while(col >= 0 && row < n){
            if(boards[row][col] == 'Q'){
                return false;
            }
            col--;
            row++;
        }
        return true;
    }
    static void solve(char[][] boards, int colIndex, List<List<String>> ans, int n){
        if(colIndex >= n){
            ArrayList<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                temp.add(new String(boards[i]));
            }
            ans.add(temp);
            return;
        }

        for(int rowIndex = 0; rowIndex<n; rowIndex++){
            if(isSafeToPlace(rowIndex, colIndex, boards, n)){
                boards[rowIndex][colIndex] = 'Q';
                solve(boards, colIndex + 1, ans, n);
                boards[rowIndex][colIndex] = '.';    // backtracking step means after considering one row , we need to backtrack so that another row in that column can take queen
            }
        }

    }
    public List<List<String>> solveNQueens(int n) {
        char[][] boards = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(boards[i], '.');
        }
        int colIndex = 0;
        int rowIndex = 0;
        List<List<String>> ans = new ArrayList<>();
        solve(boards, colIndex, ans, n);
        return ans;

    }
}
// we are going to fill queens column wise one by one from left to right and the recursively call for another column
// isSafeToPlace function checks the left upper diagonal, left horizontal row and left lower diagonal , if attack happens at any these positions

