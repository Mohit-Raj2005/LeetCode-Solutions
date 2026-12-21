class Solution {
    static boolean findEmptyCell(char[][] board, int[] emptyCell){
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(board[i][j] == '.'){
                    emptyCell[0] = i;  // storing the rowIndex of empty cell in 0 
                    emptyCell[1] = j;   // storing the colIndex of the empty cell in 1
                    return true;
                }
            }
        }
        return false;
    }
    static boolean isSafeToPlace(char[][] board, int rowIndex, int colIndex, char charValue){
        //Rules:
        //1: same horizontal row mein check karna hai same value na ho i.e, sirf col index change hoga and row index same rahega
        for(int col = 0; col < 9; col++){
            if(board[rowIndex][col] == charValue){
                return false;
            }
        }

        //2: board ke same column mein check karna hai same value na ho  i.e, sirf row index change hoga and col index same rahega
        for(int row = 0; row < 9; row++){
            if(board[row][colIndex] == charValue){
                return false;
            }
        }

        //3: same 3*3 grid mein check karna hai ki same value na ho 
        // main logic yaha aayega 
        // kisi particular rowIndex and columnINdex k liye uss 3*3 sub box ka starting rowIndex and starting colIndex pata karo then usme chek karo charValue na ho
        // Staring row = row - row % 3
        // starting col = col - col % 3;
        int startRowSubBox = rowIndex - rowIndex % 3;
        int startColSubBox = colIndex - colIndex % 3;

        // travel over the 3*3 sub box with its start row and col index
        for(int rowStart = startRowSubBox; rowStart < startRowSubBox + 3; rowStart++){
            for(int colStart = startColSubBox; colStart < startColSubBox + 3; colStart++){
                if(board[rowStart][colStart] == charValue){
                    return false;
                }
            }
        }

        // safe to place
        return true;

    }
    static boolean solveSudokuHelper(char[][] board){
        // base case mein agar koi empty cell na ho then it is solved
        int[] emptyCell = new int[2];
        if(!findEmptyCell(board, emptyCell)){
            return true;
        }

        // empty cell ka row and col index
        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];

        // one by one putting all value from 1-9 at that cell and then recursively solving rest of the problem
        for(int value = 1; value <= 9; value++){
            char charValue = (char)(value + '0');
            if(isSafeToPlace(board, rowIndex, colIndex, charValue)){
                board[rowIndex][colIndex] = charValue;   // placing the value
                if(solveSudokuHelper(board) == true){      // recursive call
                    return true; 
                }
                board[rowIndex][colIndex] = '.';        // backtracking if the value cant be placed and then checking another value of the loop 
            }
        }

        // not able to solve
        return false;
    }
    public void solveSudoku(char[][] board) {
        solveSudokuHelper(board);
    }
}