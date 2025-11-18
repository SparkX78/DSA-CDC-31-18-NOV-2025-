public class DSA_108 {
    static class ListNode{
        ListNode next;
        int data;
        ListNode(int data){
            this.data = data;
            this.next = null;
        }
    
        public static ListNode intersectionList(ListNode list1, ListNode list2){
            if(list1 == null || list2 == null) return null;
            ListNode pA = list1;
            ListNode pB = list2;
            while(pA != pB){
                pA = (pA == null)? list2 : pA.next;
                pB = (pB == null)? list1 : pB.next;
            }
            return pA;
        }
        public static void printList(ListNode head){
            ListNode curr = head;
            while(curr != null){
                System.out.print(curr.data + "->");
                curr = curr.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String[] args){
        // Create the shared tail
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);

        // Attach to List A
        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;

        // Attach to List B
        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;

        System.out.println("-------LINKED LIST A-----");
        headA.printList(headA);

        System.out.println("------ LINKED LIST B-------");
        headB.printList(headB);

        
        System.out.println("----INTERSECTION LINKED LIST----");
        ListNode intersection = ListNode.intersectionList(headA, headB);
        if (intersection != null) {
            System.out.println("Intersection at node with value: " + intersection.data);
        } else {
            System.out.println("No intersection found.");
        }




    }
}
