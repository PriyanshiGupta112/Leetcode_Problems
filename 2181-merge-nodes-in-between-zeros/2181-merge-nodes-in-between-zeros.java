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
    public ListNode mergeNodes(ListNode head) { 
        ListNode temp=head;
        ListNode trav=head.next;
        while(trav!=null){
            if(trav.val!=0){
                temp.val += trav.val;
            }
            else{
                if(trav.next!=null){
                    temp.next=trav;
                    temp=temp.next;
                }else{
                    temp.next=null;
                }
                
            }
             trav=trav.next;
        }
       return head;
    }
}