class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int left[]=new int[nums.length];
        left[0]=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<=nums[i]){
                left[i]=left[i-1]+1;
            }
            else {
                left[i]=1;
            }
        }
        int right[]=new int[nums.length];
        right[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }
            else {right[i]=1;}
        }
        int result=1;
        
        if(n>1){
            result=Math.max(result,right[1]+1);
            result=Math.max(result,left[n-2]+1);
        }
        for(int i=1;i<n-1;i++){
            result=Math.max(result,left[i-1]+1);
            result=Math.max(result,right[i+1]+1);
            if(nums[i-1]<=nums[i+1]){
                result=Math.max(result,left[i-1]+1+right[i+1]);
            }
        }
        return result;
        
    }
}