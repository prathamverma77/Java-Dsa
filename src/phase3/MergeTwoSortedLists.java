package phase3;

public class MergeTwoSortedLists {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;


        //comparing and attaching the smaller node 
        while(list1 != null && list2 !=null){
            if(list1.val <= list2.val){
                tail.next = list1;
                list1 = list1.next;
            } else{
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;

        }
        //now put wtv is remaining
        if(list1 != null){
            tail.next = list1;
        } else {
            tail.next = list2;
        }
        return dummy.next;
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
        printList(mergeTwoLists(buildList(1, 2, 4), buildList(1, 3, 4)));
        printList(mergeTwoLists(buildList(), buildList(0)));
        printList(mergeTwoLists(buildList(), buildList()));
    }
}