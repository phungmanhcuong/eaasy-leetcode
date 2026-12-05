class Solution:
    def intersectionSizeTwo(self, intervals: List[List[int]]) -> int:
        size = 0
        second = last = -1  # the two largest chosen points, second < last
        # by right end; among equal right ends the narrower interval (larger left end) first
        for start, end in sorted(intervals, key=lambda iv: (iv[1], -iv[0])):
            if start > last:  # contains none of the chosen points: take its two largest
                size += 2
                second, last = end - 1, end
            elif start > second:  # contains only `last`: take its largest point as well
                size += 1
                second, last = last, end
            # otherwise it already contains both
        return size
