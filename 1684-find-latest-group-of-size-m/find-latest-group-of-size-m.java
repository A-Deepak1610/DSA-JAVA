class Solution {
    public int findLatestStep(int[] arr, int m) {
        int n=arr.length;
        int[] lenAtIndex =new int[n+2];
        int[] countLen=new int[n+1];
        int step=-1;
        for(int i=0;i<n;i++){
            int left=lenAtIndex[arr[i]-1],right=lenAtIndex[arr[i]+1];
            int newLen=left+1+right;
            lenAtIndex[arr[i]-left]=newLen;
            lenAtIndex[arr[i]+right]=newLen;
            countLen[left]--;
            countLen[right]--;
            countLen[newLen]++;
            if(countLen[m]>0)step=i+1;
        }
        return step;
    }
}