class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int distinct=0;
        for(char ch:s.toCharArray()){
            if(freq[ch-'a']==0)distinct++;
            freq[ch-'a']++;
        }
        if(distinct<=k)return 0;
        Arrays.sort(freq);
        int del=0;
        for(int i=0;i<26;i++){
            if(freq[i]==0)continue;
            del+=freq[i];
            distinct--;
            if(distinct==k)break;
        }
        return del;
    }
}