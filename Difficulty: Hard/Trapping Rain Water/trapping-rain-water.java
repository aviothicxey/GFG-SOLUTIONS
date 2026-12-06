class Solution {
    public int maxWater(int arr[]) {
        // code here
        int n = arr.length;
        int[] lm = new int[n];
        int[] rm = new int[n];
        int lmax = Integer.MIN_VALUE;
        int rmax = Integer.MIN_VALUE;
        for(int i = 0; i < n ;i++){
            if(arr[i] > lmax){
                lmax = arr[i];
            }
            lm[i] = lmax;
        }
        for(int i = n-1;i>=0;i--){
            if(arr[i]>rmax){
                rmax=arr[i];
            }
            rm[i]=rmax;
        }
        int[] water = new int[n];
        for(int i = 0 ;i < n ; i++){
            water[i] = Math.min(lm[i],rm[i]) - arr[i];
        }
        int sum = 0;
        for(int i : water){
            sum += i;
        }
        return sum;
    }
}
