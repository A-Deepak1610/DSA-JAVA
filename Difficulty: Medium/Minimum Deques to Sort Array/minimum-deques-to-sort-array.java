class Solution {
    public int minDeques(int[] arr) {
        int n=arr.length;
        int[][] pair=new int[n][2];
        for(int i=0;i<n;i++)pair[i]=new int[]{arr[i],i};
        Arrays.sort(pair,(a,b)->Integer.compare(a[0],b[0]));
        boolean increasing=false;
        int count=1;
        for(int i=1;i<n;i++){
            if(pair[i][1]>pair[i-1][1])increasing=true;
            else{
                if(increasing){
                    count++;
                    increasing=false;
                }
            }
        }
        return count;
    }
};