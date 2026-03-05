function ListNode(val, next) {
    this.val = (val === undefined ? 0 : val)
    this.next = (next === undefined ? null : next)
}

var addTwoNumbers = function(l1, l2) {
    let carry = 0;
    let dummy = new ListNode(0);
    let current = dummy;


    while (l1 || l2 || carry) {
        const l1Val = l1 != null ? l1.val : 0;
        const l2Val = l2 != null ? l2.val : 0;

        const result = l1Val + l2Val + carry;
        carry = result >= 10 ? 1 : 0;
        const remainer = result % 10;

        current.next = new ListNode(remainer);
        current = current.next;

        l1 = l1 != null ? l1.next : null;
        l2 = l2 != null ? l2.next : null;
    }

    return dummy.next;
}


function printList(list) {
    let current = list;
    while (current) {
        console.log(current.val);
        current = current.next;
    }
}

function createList(arr) {
    let head = null;
    for (let i = 0; i < arr.length; i++) {
        head = new ListNode(arr[i], head);
    }
    return head;
}

function test() {
    let l1 = createList([9, 9, 9, 9, 9, 9, 9]);
    let l2 = createList([9, 9, 9, 9]);
    let result = addTwoNumbers(l1, l2);
    printList(result);
}

if (require.main === module) {
    test();
}