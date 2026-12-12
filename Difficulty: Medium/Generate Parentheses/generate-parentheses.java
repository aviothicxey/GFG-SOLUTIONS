class Solution {
    public ArrayList<String> generateParentheses(int n) {
        // code here
        n = n/2;
        ArrayList<String> ans = new ArrayList<>();
        rec(n , 0,0,"",ans);
        return ans;
    }
    void rec(int n , int open , int close , String s ,ArrayList<String> ans){
        if(s.length() ==  2*n){
            ans.add(s);
            return;
        }
        if(open < n){
            rec(n,open + 1 ,close , s + "(" ,ans);
        }
        if(close < open){
            rec(n,open , close +1,s+")",ans);
        }
    }
}