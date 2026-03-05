package org.example;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        int overflow = 0;
        ListNode resultList = null;
        ListNode finalResult = null;
        while (l1 !=null || l2 !=null || overflow != 0) {
            int l1Val = l1 != null ? l1.val : 0;
            int l2Val = l2 != null ? l2.val : 0;

            int result = l1Val + l2Val + overflow;
            overflow = result >= 10 ? 1 : 0;
            int remainer = result % 10;

            if (resultList==null){
                resultList = new ListNode(remainer);
                finalResult = resultList;
            }else {
                ListNode nextNode = new ListNode(remainer);
                resultList.next = nextNode;
                resultList = nextNode;
            }

            l1 = l1 != null ? l1.next : null;
            l2 = l2 != null ? l2.next : null;

        }

        return finalResult;
    }
}