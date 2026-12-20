class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(st.isEmpty()){
                if(ch=='}' || ch==']' || ch==')'){
                    return false;
                }
                st.push(ch);
            }else{
            char c=ch;
            if(st.peek()=='{' && c=='}' || st.peek()=='(' && c==')' || st.peek()=='[' && c==']'){
                st.pop();
            }else{
                if(c=='{' || c=='(' || c=='['){
                    st.push(c);
                }else{
                    return false;
                }
            }}
        }
        return st.isEmpty();
    }
}