class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<String> st=new Stack<>();
        for(int i=0;i<n;i++){
            String str=tokens[i];
            if(str.equals("+")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                int c=a+b;
                String c1=String.valueOf(c);
                st.push(c1);
            }
            else if(str.equals("-")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                int c=b-a;
                String c1=String.valueOf(c);
                st.push(c1);
            }
            else if(str.equals("*")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                int c=a*b;
                String c1=String.valueOf(c);
                st.push(c1);
            }
            else if(str.equals("/")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                int c=b/a;
                String c1=String.valueOf(c);
                st.push(c1);
            }else{
                st.push(str);
            }
        }
        int a=Integer.parseInt(st.pop());
        return a;
    }
}