package phase3;

public class ReverseLinkedListRecursive {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode reverseList(ListNode head) {
        // 1. Base case
        if (head == null || head.next == null) {
            return head;
        }

        // 2. Recurse on the rest of the list
        ListNode newHead = reverseList(head.next);

        // 3. Flip the link and cut the old forward connection
        head.next.next = head;
        head.next = null;

        return newHead;
    }
}