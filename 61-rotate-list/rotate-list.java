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
    public int length(ListNode head){
        int size=0;
        ListNode temp=head;
        while(temp!=null){
            size+=1;
            temp=temp.next;
        }
        return size;
    }
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }
        int len=length(head);
        k=k%len;
        if(k==0){
            return head;
        }
        ListNode store=head;
        ListNode temp=head;
        for(int i=0;i<len-k-1;i++){
            temp=temp.next;
        }
        ListNode newHead=temp.next;
        temp.next=null;
        ListNode temp2=newHead;
        while(temp2!=null && temp2.next!=null){
            temp2=temp2.next;
        }
        temp2.next=head;
        return newHead;
    }
}