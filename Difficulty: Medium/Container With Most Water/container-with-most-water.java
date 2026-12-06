class Solution {
    public int maxWater(int arr[]) {
        // Code Here
        int n =arr.length;
        int lp = 0;
        int rp = n-1;
        int maxArea = Integer.MIN_VALUE;
        for(int i= 0 ; i< n ;i++){
            int w = rp - lp;
            int h = Math.min(arr[lp],arr[rp]);
            int currWater = w * h;
            maxArea = Math.max(maxArea,currWater);
            if(arr[lp]< arr[rp] ){
                lp++;
            }else{
                rp--;
            }
        }
        return maxArea;
    }
}