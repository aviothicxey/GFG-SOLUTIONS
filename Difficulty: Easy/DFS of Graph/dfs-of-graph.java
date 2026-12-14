class Solution {
  public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
    // code here
    ArrayList<Integer> list = new ArrayList<>();
    boolean[] vis = new boolean[adj.size()];
    
    for (int i = 0; i < adj.size(); i++) {
      if (vis[i] == false ){
          dfs(adj , vis , list , i);
      }
    }
    return list;
  }
  void dfs(ArrayList<ArrayList<Integer>> adj , boolean[] vis ,
  ArrayList<Integer> list , int i ){
      vis[i]= true;
      list.add(i);
      for(int x : adj.get(i)){
          if(vis[x] == false){
              dfs(adj,vis,list,x);
          }
      }
  }
}