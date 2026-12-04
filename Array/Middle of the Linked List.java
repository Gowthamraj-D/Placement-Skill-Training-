class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode current1 = head;
        ListNode current2 = head;
        while(current2!=null&&current2.next!=null){
            current1=current1.next;
            current2=current2.next.next;            
        }
        return current1;
    }
}
