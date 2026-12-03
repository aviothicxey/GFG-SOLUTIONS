class Solution {
    public ArrayList<String> binstr(int n) {
        // code here
        ArrayList<String> ans = new ArrayList<>();
        backtrack(ans , n , "",0);
        return ans;
        
    }
    void backtrack(ArrayList<String> ans , int n , String curr , int i){
        if(i == n){
            ans.add(curr);
            return;
        }
        
        backtrack(ans , n , curr + "0", i+1);
       
        backtrack(ans , n , curr + "1" , i+1);
        
    }
}
