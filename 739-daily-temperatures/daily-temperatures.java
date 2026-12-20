class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
       int n=temperatures.length; 
       Stack<Integer> stack=new Stack<>();
       stack.push(n-1);
       int[] ans=new int[n];
       ans[n-1]=0;
       for(int i=n-2;i>=0;i--){
        while(!stack.isEmpty() && temperatures[stack.peek()]<=temperatures[i]){
          stack.pop();
        }
        if(!stack.isEmpty()){
            ans[i]=stack.peek()-i;
        }else{
            ans[i]=0;
        }
        stack.push(i);
       }
       return ans;
    }
}