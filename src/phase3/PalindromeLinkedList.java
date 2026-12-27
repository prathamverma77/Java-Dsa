package phase3;

public class PalindromeLinkedList {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        ListNode  slow = head;
        ListNode  fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode  prev = null;
        ListNode  curr = slow;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode  p1 = head;
        ListNode  p2 = prev;
        while(p2 != null){
            if(p1.val != p2.val){
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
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
        System.out.println(isPalindrome(buildList(1, 2, 2, 1)));
        System.out.println(isPalindrome(buildList(1, 2, 3, 2, 1)));
        System.out.println(isPalindrome(buildList(1, 2)));
        System.out.println(isPalindrome(buildList(1)));
        System.out.println(isPalindrome(buildList()));
    }
}