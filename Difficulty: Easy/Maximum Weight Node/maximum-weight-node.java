class Solution {
    public int maxWeightNode(int[] exits) {
        int maxWeight=Integer.MIN_VALUE;
        int node=0;
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<exits.length;i++)map.put(i,0);
        for(int i=0;i<exits.length;i++){
            if(exits[i]!=-1)map.put(exits[i],map.get(exits[i])+i);
        }
        for(int i=0;i<exits.length;i++){
            if(map.get(i)==maxWeight)node=i;
            else if(map.get(i)>maxWeight){
                node=i;
                maxWeight=map.get(i);
            }
        }
        return node;
    }
}