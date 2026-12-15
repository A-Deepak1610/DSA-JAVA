class Solution {
    int m,n;
    public int[][] findFarmland(int[][] land) {
        List<int []> res=new ArrayList<>();
        m=land.length;
        n=land[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int r=i,c=j;
                    while(r+1<m&&land[r+1][j]==1)r++;
                    while(c+1<n&&land[r][c+1]==1)c++;
                    res.add(new int[]{i,j,r,c});
                    for(int I=i;I<=r;I++){
                        for(int J=j;J<=c;J++)land[I][J]=0;
                    }
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}