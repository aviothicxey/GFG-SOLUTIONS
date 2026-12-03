class Solution {
    public ArrayList<String> permutation(String s) {
        // code here
        ArrayList<String> ans = new ArrayList<>();
        backtrack(s,0,ans);
        Collections.sort(ans);
        return ans;
        
    }
    String swap(String s , int i , int j){
        char[] c= s.toCharArray();
        char ch = c[i];
        c[i] = c[j];
        c[j] =ch;
        return new String(c);
    }
    void backtrack(String s , int index , ArrayList<String> ans){
        if(index == s.length()){
            ans.add(s);
            return;
        }
        for(int i =index;i < s.length();i++){
            s = swap(s,index,i);
            backtrack(s,index+1 ,ans);
            s = swap(s,index,i);
        }
    }
}