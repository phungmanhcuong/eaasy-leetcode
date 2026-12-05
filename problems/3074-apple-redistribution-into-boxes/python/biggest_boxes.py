class Solution:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:
        apples = sum(apple)
        boxes = 0
        for c in sorted(capacity, reverse=True):  # biggest box first
            if apples <= 0:
                break
            apples -= c
            boxes += 1
        return boxes
