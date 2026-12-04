class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int maxSum =Integer.MIN_VALUE;
        int sum =0;
        for(int i : arr){
            sum+= i;
            maxSum = Math.max(sum , maxSum);
            if(sum <0){
                sum =0;
            }
            
        }
        return maxSum;
    }
}
