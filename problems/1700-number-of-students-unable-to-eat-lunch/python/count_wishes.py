class Solution:
    def countStudents(self, students: List[int], sandwiches: List[int]) -> int:
        want = [students.count(0), students.count(1)]  # how many students want each kind
        for i, s in enumerate(sandwiches):
            if want[s] == 0:
                return len(sandwiches) - i  # nobody left wants the top sandwich: everyone left is stuck
            want[s] -= 1  # the queue keeps turning until someone takes it
        return 0
