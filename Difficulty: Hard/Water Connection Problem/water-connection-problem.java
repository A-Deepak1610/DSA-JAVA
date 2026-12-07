class Solution {
    ArrayList<ArrayList<Integer>> solve(int n, int p, int[] a, int[] b, int[] d) {
        int[] outgoing=new int[n+1];
        int[] incoming=new int[n+1];
        int[] diameter=new int[n+1];
        for(int i=0;i<a.length;i++){
            outgoing[a[i]]=b[i];
            incoming[b[i]]=a[i];
            diameter[a[i]]=d[i];
        }
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(outgoing[i]!=0&&incoming[i]==0){
                int curr=outgoing[i];
                int minD=diameter[i];
                while(outgoing[curr]!=0){
                    minD=Math.min(minD,diameter[curr]);
                    curr=outgoing[curr];
                }
                ArrayList<Integer> triple=new ArrayList<>();
                triple.add(i);
                triple.add(curr);
                triple.add(minD);
                ans.add(triple);
            }
        }
        return ans;
    }
}