class Solution {
    public int calPoints(String[] operations) {
        int n=operations.length;
        Stack<String> st=new Stack<>();
        for(int i=0;i<n;i++){
            String s=operations[i];
            if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                int num=Integer.parseInt(st.peek());
                int num1=num*2;
                String s1=String.valueOf(num1);
                st.push(s1);
            }
            else if(s.equals("+")){
                int num1=Integer.parseInt(st.pop());
                int num2=Integer.parseInt(st.pop());
                int res=num1+num2;
                String s1=String.valueOf(res);
                String s2=String.valueOf(num2);
                String s3=String.valueOf(num1);
                st.push(s2);
                st.push(s3);
                st.push(s1);
            }else{
                st.push(s);
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            int a=Integer.parseInt(st.pop());
            sum+=a;
        }
        return sum;
    }
}