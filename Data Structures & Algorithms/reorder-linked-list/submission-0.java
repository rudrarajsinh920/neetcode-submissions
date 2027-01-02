/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        if (head == null) {
            return;
        }

        ListNode curr = head;
        List<ListNode> store = new ArrayList<>();
        while (curr != null) {
            store.add(curr);
            curr = curr.next;
        }

        int i = 0, j = store.size() - 1;

        while (i < j) {
            store.get(i).next = store.get(j);
            i++;

            if (i >= j) {
                break;
            }
            store.get(j).next = store.get(i);
            j--;
        }
            store.get(i).next = null;
    }
}
