class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> onBulbs=new ArrayList<>();
        boolean[] b=new boolean[101];
        for(Integer bulb:bulbs)b[bulb]=!b[bulb];
        for(int i=1;i<101;i++)if(b[i])onBulbs.add(i);
        return onBulbs;
    }
}