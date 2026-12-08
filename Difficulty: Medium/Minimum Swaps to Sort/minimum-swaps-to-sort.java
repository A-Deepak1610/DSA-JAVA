class Solution {
    public int minSwaps(int arr[]) {
        int n=arr.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++)map.put(arr[i],i);
        Arrays.sort(arr);
        int swaps=0;
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            if(map.get(arr[i])==i||visited[i])continue;
            int j=i;
            int cycleLength=0;
            while(!visited[j]){
                visited[j]=true;
                j=map.get(arr[j]);
                cycleLength++;
            }
            swaps+=cycleLength-1;
        }
        return swaps;
    }
}