def run(args):
    """args: [only_a, only_b, shared]: the values before the junction in each list, and the shared tail.

    Returns the index of the returned node within list A, or -1 for None.
    """
    only_a, only_b, shared_values = args

    def build(values, tail):
        head = tail
        for v in reversed(values):
            head = ListNode(v, head)
        return head

    shared = build(shared_values, None)
    head_a = build(only_a, shared)
    head_b = build(only_b, shared)
    res = Solution().getIntersectionNode(head_a, head_b)
    i = 0
    node = head_a
    while node:
        if node is res:
            return i
        node = node.next
        i += 1
    return -1 if res is None else -2  # -2: a node that is not in list A
