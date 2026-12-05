class Solution:
    def nextLargerNodes(self, head: Optional[ListNode]) -> List[int]:
        values = []
        answer = []
        waiting = []  # positions without a larger value yet; their values decrease
        node = head
        while node:
            while waiting and values[waiting[-1]] < node.val:
                answer[waiting.pop()] = node.val  # this node is the first larger value after that position
            waiting.append(len(values))
            values.append(node.val)
            answer.append(0)  # stays 0 if nothing larger follows
            node = node.next
        return answer
