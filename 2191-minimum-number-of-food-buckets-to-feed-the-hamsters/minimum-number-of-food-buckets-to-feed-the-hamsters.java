class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int foodBucket=0;
        boolean[] food=new boolean[n];
        for(int i=0;i<n;i++){
            boolean right=false,left=false;
            if(hamsters.charAt(i)=='H'){
                if(i>0&&food[i-1]){
                    left=true;
                    continue;
                }
                if(i<n-1&&hamsters.charAt(i+1)=='.'){
                    right=true;
                    food[i+1]=true;
                    foodBucket++;
                }
                else if(i>0&&!food[i-1]&&hamsters.charAt(i-1)=='.'){
                    left=true;
                    food[i-1]=true;
                    foodBucket++;
                    continue;
                }

                if(!right)return -1;
            }
        }
        return foodBucket;
    }
}