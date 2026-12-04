// class Solution {
//     Boolean[] dp;
//     Set<String> set;
//      List<String> res;
//     public List<String> wordBreak(String s, List<String> wordDict) {
//         set=new HashSet<>(wordDict);
//         res=new ArrayList<>();
//         dp=new Boolean[s.length()];
//         solve(s,set,0);
//         backtrack(s,0,new StringBuilder());
//         return res;
//     }
//     private boolean solve(String s,Set<String> wordDict,int st){
//         if(st==s.length())return true;
//         if(dp[st]!=null)return dp[st];
//         for(int i=st;i<s.length();i++){
//             String word=s.substring(st,i+1);
//             if(wordDict.contains(word)){
//                 if(solve(s,wordDict,i+1))return dp[st]=true;
//             }
//         }
//         return dp[st]=false;
//     }
//     private void backtrack(String s ,int st,StringBuilder curr){
//         if(st==s.length()){
//             if(curr.length()>0){
//                 curr.deleteCharAt(curr.length()-1);
//                 res.add(curr.toString());
//             }
//             return;
//         }
//         if(dp[st]!=null&&!dp[st])return;
//         for(int i=st;i<s.length();i++){
//             String word=s.substring(st,i+1);
//             if(set.contains(word)){
//                 int len=curr.length();
//                 curr.append(word).append(" ");
//                 backtrack(s, i + 1, curr);
//                 curr.setLength(len);
//             }
//         }
//     }
    class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        HashSet<String> hs = new HashSet<>(wordDict);
        return wordBreakHelper(s, 0, hs);
    }

    private List<String> wordBreakHelper(String s, int start, HashSet<String> dict) {
        List<String> validSubstr = new ArrayList<>();

        if (start == s.length())
            validSubstr.add("");
        for (int end = start + 1; end <= s.length(); end++) {
            String prefix = s.substring(start, end);
            if (dict.contains(prefix)) {
                List<String> suffixes = wordBreakHelper(s, end, dict);
                for (String suffix : suffixes) {
                    validSubstr.add(prefix + (suffix.equals("") ? "" : " ") + suffix);
                }
            }
        }
        return validSubstr;
    }
}
