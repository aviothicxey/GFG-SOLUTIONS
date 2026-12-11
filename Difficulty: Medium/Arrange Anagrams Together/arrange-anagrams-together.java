class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        // code here
        HashMap<String,ArrayList<String>> map = new HashMap<>();
        for(String s : arr){
            int cnt[] = new int[26];
            for(char c : s.toCharArray()){
                cnt[c -'a']++;
            }
            String key = Arrays.toString(cnt);
            map.putIfAbsent(key,new ArrayList<>());
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
}