class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] prefix=new int[n];
        int[] sufix=new int[n];
        int currLen=1;
        sufix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1])currLen++;
            else currLen=1;
            sufix[i]=currLen;
        }
        prefix[0]=1;
        currLen=1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1])currLen++;
            else currLen=1;
            prefix[i]=currLen;
        }
        int maxLen=0;
        for(int i=0;i<n;i++){
            maxLen=Math.max(maxLen,Math.max(prefix[i],sufix[i]));
            if(i>0&&nums[i]<nums[i-1]){
                int len=prefix[i-1];
                int num=nums[i-1];
                len++;
                if(i<n-1&&num<=nums[i+1])len+=sufix[i+1];
                maxLen=Math.max(maxLen,len);
            }
            if(i<n-1&&nums[i]>nums[i+1]){
                int len=sufix[i+1];
                int num=nums[i+1];
                len++;
                if(i>0&&num>=nums[i-1])len+=prefix[i-1];
                maxLen=Math.max(maxLen,len);
            }
        }
        return maxLen;
    }
}