class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(stack.isEmpty())stack.add(ch);
            else{
                if(Math.abs(stack.peek()-ch)==1||Math.abs(stack.peek()-ch)==25){
                    stack.pop();
                }
                else{
                    stack.add(ch);
                }
            }
        }
        return stack.stream()
            .map(String::valueOf)
            .collect(Collectors.joining());

    }
}