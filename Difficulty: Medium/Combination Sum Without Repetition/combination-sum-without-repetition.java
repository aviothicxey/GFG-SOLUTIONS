class Solution {
    public ArrayList<ArrayList<Integer>> uniqueCombinations(int[] arr, int target) {
        // code here
        Arrays.sort(arr);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        rec(arr,target , ans,0 , new ArrayList<>());
        return ans;
    }
    void rec(int[]arr , int target , ArrayList<ArrayList<Integer>> ans ,
    int index , ArrayList<Integer> curr){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i = index ; i < arr.length ; i++){
            if(i >index && arr[i] == arr[i-1])continue;
            if(arr[i] > target) break;
            curr.add(arr[i]);
            rec(arr,target - arr[i],ans, i + 1 , curr);
            curr.remove(curr.size()-1);
        }
    }
}