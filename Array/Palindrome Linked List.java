class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Start reversing from the middle (slow)
        ListNode prev = null;
        ListNode current = slow;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        ListNode first = head;
        current = prev;
        while (current != null) {
            if (first.val != current.val) {
                return false;
            }
            first = first.next;
            current = current.next;
        }

        return true;
    }
}
