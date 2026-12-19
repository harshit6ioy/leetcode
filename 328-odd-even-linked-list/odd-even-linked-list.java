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
    public ListNode oddEvenList(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode oddy=new ListNode(-1);
        ListNode evenly=new ListNode(-1);
        ListNode tempo=oddy;
        ListNode tempe=evenly;
        ListNode temp=head;
        int count=1;
        while(temp!=null){
            if(count%2==0){
                tempe.next=temp;
                tempe=tempe.next;
            }else{
                tempo.next=temp;
                tempo=tempo.next;
            }
            temp=temp.next;
            count+=1;
        }
        tempe.next=null;
        tempo.next=evenly.next;
        return oddy.next;
    }
}