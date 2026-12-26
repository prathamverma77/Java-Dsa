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
}