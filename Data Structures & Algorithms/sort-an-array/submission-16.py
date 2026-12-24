class Solution:
    def sortArray(self, nums: List[int]) -> List[int]:
        if len(nums) < 2:
            return nums
            
        # Counter написан на C и считает частоты мгновенно
        counts = Counter(nums)
        
        # min() и max() тоже работают на уровне C
        low, high = min(counts), max(counts)
        
        # chain.from_iterable + repeat склеивают результат на уровне C без лишних аллокаций
        return list(chain.from_iterable(
            repeat(x, counts[x]) for x in range(low, high + 1) if x in counts
        ))
