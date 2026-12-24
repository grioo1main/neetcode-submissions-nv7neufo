import random

class Solution:
    def sortArray(self, nums):
        if len(nums) <= 1:
            return nums

        pivot = nums[random.randint(0, len(nums) - 1)]

        left = [x for x in nums if x < pivot]
        middle = [x for x in nums if x == pivot]
        right = [x for x in nums if x > pivot]

        return self.sortArray(left) + middle + self.sortArray(right)