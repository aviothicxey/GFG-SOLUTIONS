class Solution {
    public ArrayList<ArrayList<Integer>> nQueen(int n) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        backtrack(0,new int[n][n] , ans);
        return ans;
    }
    
    void backtrack(int row , int[][]mat ,
    ArrayList<ArrayList<Integer>>ans){
        int n = mat.length;
        if(row == n){
            ArrayList<Integer> add = new ArrayList<>();
            for(int i = 0 ; i < n ;i++){
                for(int j = 0 ; j < n ; j++){
                    if(mat[i][j] == 1){
                    add.add(j+1); //1-based indexing.
                    }
                }
            }
            ans.add(add);
            return;
        }
        for(int i =0;i< n ;i++){
            if(isSafe(mat,row,i)){
                mat[row][i] =1;
                backtrack(row+1,mat,ans);
                mat[row][i] =0;
            }
        }
    }
    boolean isSafe(int[][] mat,int row , int col){
        int n = mat.length;
        int i =0;
        int j=0;
        for(i = 0 ;i < row ; i++){
            if(mat[i][col] == 1)return false;
        }
        i = row - 1;
        j = col - 1;

        while(i >= 0 && j >= 0){
            if(mat[i][j] == 1) return false;
            i--;
            j--;
        }
        i = row - 1;
        j = col + 1;

        while(i >= 0 && j < n){
            if(mat[i][j] == 1) return false;
            i--;
            j++;
        }
        return true;
    }
}