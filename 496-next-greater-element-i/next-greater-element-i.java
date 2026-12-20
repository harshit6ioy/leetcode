class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n2;i++){
            list.add(nums2[i]);
        }
        
        int[] ans=new int[n1];
        for(int i=0;i<n1;i++){
            Stack<Integer> st=new Stack<>();
            int index=list.indexOf(nums1[i]);
            if(index==-1){
                ans[i]=-1;
                continue;
            }
            boolean find=false;
            for(int j=index+1;j<n2;j++){
                if(nums2[j]>=nums1[i]){
                    ans[i]=nums2[j];
                    find=true;
                    break;
                }
            }
            if(find==false){
                ans[i]=-1;
            }

        }
        return ans;
    }
}