## The task

Implement a linked list with `get(index)`, `addAtHead`, `addAtTail`, `addAtIndex(index, val)` (insert before
the node at `index`; `index == length` appends; larger is ignored) and `deleteAtIndex(index)` (ignored when
invalid).

## Background

A design exercise whose difficulty is entirely in the **special cases**: empty list, first node, last node,
invalid index. Two devices remove almost all of them.

**1. A sentinel (dummy) head.** A permanent node in front of the real first node gives **every** real node a
predecessor. Inserting or deleting at position 0 is then the same code as anywhere else:

```text
prev = node before position index        (the sentinel when index = 0)
insert:  node.next = prev.next;  prev.next = node
delete:  prev.next = prev.next.next
```

**2. A size counter.** Index validation becomes one comparison, done before touching any pointer:

| Operation | Valid indices |
|---|---|
| `get`, `deleteAtIndex` | `0 ≤ index < size` |
| `addAtIndex` | `0 ≤ index ≤ size` (equal to size: append) |

With these, `addAtHead` and `addAtTail` are `addAtIndex(0, …)` and `addAtIndex(size, …)`: **one** insertion
routine, one deletion routine.

**Singly or doubly linked.** In a singly linked list every operation walks from the head: O(index), and
`addAtTail` is O(n) unless a tail pointer is maintained (which reintroduces special cases when the last node
is deleted). A **doubly linked list with two sentinels** keeps the code uniform, makes both ends O(1), and
allows walking from the nearer end: at most n/2 steps. The price is two pointers to maintain per change:

```text
insert node before nxt:   node.prev = nxt.prev;  node.next = nxt;  nxt.prev.next = node;  nxt.prev = node
remove node:              node.prev.next = node.next;  node.next.prev = node.prev
```

The order of the four assignments in the insertion matters: `nxt.prev` must be read before it is overwritten.

These are the building blocks of LRU caches (146), deques (641) and browser histories (1472).

## Approaches

### 1. Singly linked list with a sentinel head and a size counter

**Complexity.** O(index) per operation; `addAtTail` is O(n).

**Choose it when** asked this question; the least code.

<!-- code: singly_with_sentinel -->

### 2. Doubly linked list with head and tail sentinels; walk from the nearer end

**Complexity.** O(min(index, n − index)) per operation; both ends O(1).

**Choose it when** operations at the tail are frequent.

<!-- code: doubly_with_two_sentinels -->

## The general form

*Sentinel nodes turn boundary cases into the general case:*

- 707 Design Linked List.
- 203 Remove Linked List Elements, 19 Remove Nth Node From End, 21 Merge Two Sorted Lists (a dummy head).
- 146 LRU Cache, 641 Design Circular Deque, 432 All O`one Data Structure (two sentinels).
- 430 Flatten a Multilevel Doubly Linked List.
- 1472 Design Browser History.

## Edge cases

- Operations on an empty list.
- `addAtIndex` with `index == size` (append) and `index > size` (ignored).
- Deleting the first, the last and the only node.
- `get` just past the end.

## Related problems

- 146 LRU Cache, 641 Design Circular Deque, 203 Remove Linked List Elements, 206 Reverse Linked List.
