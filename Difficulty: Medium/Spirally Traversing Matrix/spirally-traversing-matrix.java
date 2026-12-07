class Solution {
    public ArrayList<Integer> spirallyTraverse(int[][] mat) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int m = mat.length;
        int n = mat[0].length;
        int top = 0;
        int right = mat[0].length -1;
        int bottom = mat.length-1;
        int left = 0;
        while(left <= right && top <= bottom){
            for(int i = left ; i<=right ;i++){
                list.add(mat[top][i]);
            }top++;
            for(int i = top ; i <= bottom ;i++){
                list.add(mat[i][right]);
            }right--;
            if(top <= bottom){
                for(int i = right ; i>=left ;i--){
                    list.add(mat[bottom][i]);
                }bottom--;
            }
            if(left<=right){
                for(int i = bottom ; i >= top ; i--){
                    list.add(mat[i][left]);
                }left++;
            }
        }
        return list;
    }
}
