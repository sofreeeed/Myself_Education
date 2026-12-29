package LeetCode.medium.add_two;

public class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; }
    public ListNode getNext(ListNode next) {
        this.next = next;
        return next;
    }
    public void setNext(ListNode next) {
        this.next = next;
    }
}
