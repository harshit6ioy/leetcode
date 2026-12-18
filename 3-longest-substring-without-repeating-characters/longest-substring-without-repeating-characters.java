class Solution {
    public int lengthOfLongestSubstring(String s) {
      int n=s.length();
      int left=0;
      int len=0;
      int maxlen=0;
      HashSet<Character> set=new HashSet<>();
      for(int right=0;right<n;right++){
        Character ch=s.charAt(right);
        while(set.contains(s.charAt(right))){
            set.remove(s.charAt(left));
            left++;
        }
        set.add(ch);
        len=right-left+1;
        maxlen=Math.max(len,maxlen);
      } 
      return maxlen; 
    }

}