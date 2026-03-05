class ListNode {
    val: number;
    next: ListNode | null;

    constructor(val: number = 0, next: ListNode | null = null) {
        this.val = val;
        this.next = next;
    }
}

function addTwoNumbers(l1: ListNode | null, l2: ListNode | null): ListNode | null {
    let carry = 0;
    const dummy = new ListNode(0);
    let current = dummy;

    while (l1 || l2 || carry) {
        const sum = (l1 ? l1.val : 0) + (l2 ? l2.val : 0) + carry;
        carry = Math.floor(sum / 10);
        current.next = new ListNode(sum % 10);
        current = current.next;

        l1 = l1 ? l1.next : null;
        l2 = l2 ? l2.next : null;
    }

    return dummy.next;
}

function printList(list: ListNode | null): void {
    let current = list;
    while (current) {
        console.log(current.val);
        current = current.next;
    }
}

function createList(arr: number[]): ListNode | null {
    if (arr.length === 0) return null;
    let head: ListNode | null = new ListNode(arr[0]);
    for (let i = 1; i < arr.length; i++) {
        head = new ListNode(arr[i], head);
    }
    return head;
}

function test(): void {
    const l1 = createList([3, 4, 2]);
    const l2 = createList([4, 6, 5]);
    const result = addTwoNumbers(l1, l2);
    printList(result);
}

if (require.main === module) {
    test();
}