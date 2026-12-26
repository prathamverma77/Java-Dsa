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

    private static ListNode buildList(int... vals) {
        if (vals.length == 0) return null;
        ListNode head = new ListNode(vals[0]);
        ListNode curr = head;
        for (int i = 1; i < vals.length; i++) {
            curr.next = new ListNode(vals[i]);
            curr = curr.next;
        }
        return head;
    }

    private static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        printList(reverseList(buildList(1, 2, 3, 4)));
        printList(reverseList(buildList(1)));
        printList(reverseList(buildList()));
    }
}