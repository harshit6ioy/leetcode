/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(-1);
        int finalsum=0;
        ListNode temp1=l1;
        ListNode temp2=l2;
        int a=temp1.val+temp2.val;
        ListNode newHead=new ListNode(a%10);
        int carry=0;
        if(a>=10){
            carry=1;
        }else{
            carry=0;
        }
        dummy.next=newHead;
        ListNode temp=newHead;
        temp1=temp1.next;
        temp2=temp2.next;
        while(temp1!=null && temp2!=null){
            int sum=carry+temp1.val+temp2.val;
            if(sum>=10){
                carry=1;
                sum-=10;
            }else{
                carry=0;
            }
            temp.next=new ListNode(sum);
            finalsum+=sum;
            temp1=temp1.next;
            temp2=temp2.next;
            temp=temp.next;
        }
        while(temp1!=null){
            int sum=carry+temp1.val;
            if(sum>=10){
                carry=1;
                sum-=10;
            }else{
                carry=0;
            }
            temp.next=new ListNode(sum);
            finalsum+=sum;
            temp1=temp1.next;
            temp=temp.next;
        }
        while(temp2!=null){
            int sum=carry+temp2.val;
            if(sum>=10){
                carry=1;
                sum-=10;
            }else{
                carry=0;
            }
            temp.next=new ListNode(sum);
            finalsum+=sum;
            temp2=temp2.next;
            temp=temp.next;
        }
        if(carry==1){
            temp.next=new ListNode(carry);
        }
        return dummy.next;
    }
}