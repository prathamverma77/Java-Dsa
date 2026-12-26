package phase3;

public class MiddleOfLinkedList {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head; 

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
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

    public static void main(String[] args) {
        ListNode[] tests = {
            buildList(1, 2, 3, 4, 5),
            buildList(1, 2, 3, 4, 5, 6),
            buildList(1),
            buildList()
        };

        for (ListNode head : tests) {
            ListNode mid = middleNode(head);
            System.out.println(mid == null ? "null" : mid.val);
        }
    }
}