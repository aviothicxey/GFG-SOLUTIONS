class Solution {
  public void rotateMatrix(int[][] mat) {
    // code here
    int m = mat.length;
    int n = mat[0].length;
    
    reverse(mat);
    
    for (int i = 0; i < m; i++) {
      for (int j = i+1; j < n; j++) {
        int temp = mat[i][j];
        mat[i][j] = mat[j][i];
        mat[j][i] = temp;
      }
    }
  }
  
  void reverse(int[][]arr){
      for(int i= 0;i<arr.length;i++){
          int left = 0;
          int right = arr[i].length-1;
          while(left<right){
              int temp = arr[i][left];
              arr[i][left]=arr[i][right];
              arr[i][right] = temp;
              left++;
              right--;
          }
      }
      
  }
}