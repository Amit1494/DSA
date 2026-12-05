class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch :s.toCharArray()){
            if(stack.size()>0){
                int diff=Math.abs(stack.get(stack.size()-1)-ch);
                if(diff==1||diff==25){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder sb = new StringBuilder();

for(char ch : stack) {
    sb.append(ch);
}

return sb.toString();
        
    }
}