package phase3;

public class LinkedListCycle {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;


        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }

        }
        return false;
    }

    public static void main(String[] args) {
        // 1. Cycle: 3 -> 2 -> 0 -> -4 -> (back to 2)
        ListNode a = new ListNode(3);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(0);
        ListNode d = new ListNode(-4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = b;
        System.out.println(hasCycle(a));

        // 2. No cycle: 1 -> 2 -> null
        ListNode x = new ListNode(1);
        x.next = new ListNode(2);
        System.out.println(hasCycle(x));

        // 3. Self-loop: 1 -> 1
        ListNode self = new ListNode(1);
        self.next = self;
        System.out.println(hasCycle(self));

        // 4. Empty list
        System.out.println(hasCycle(null));
    }
}