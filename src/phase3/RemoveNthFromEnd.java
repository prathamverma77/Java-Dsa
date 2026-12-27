package phase3;

public class RemoveNthFromEnd {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        // 1. Dummy node pointing to head
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        // 2. Move fast ahead by n + 1 steps
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // 3. Move both pointers until fast hits the end
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // 4. slow is right before the node to remove
        slow.next = slow.next.next;

        // 5. Return real head
        return dummy.next;
    }
}