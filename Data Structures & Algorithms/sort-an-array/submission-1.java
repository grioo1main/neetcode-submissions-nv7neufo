class Solution {
    private final Random random = new Random();

    public int[] sortArray(int[] nums) {
        List<Integer> list = new ArrayList<>();

        for (int num : nums) {
            list.add(num);
        }

        List<Integer> sorted = quickSort(list);

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sorted.get(i);
        }

        return nums;
    }

    private List<Integer> quickSort(List<Integer> nums) {
        if (nums.size() <= 1) {
            return nums;
        }

        int pivot = nums.get(random.nextInt(nums.size()));

        List<Integer> left = new ArrayList<>();
        List<Integer> middle = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for (int num : nums) {
            if (num < pivot) {
                left.add(num);
            } else if (num == pivot) {
                middle.add(num);
            } else {
                right.add(num);
            }
        }

        left = quickSort(left);
        right = quickSort(right);

        left.addAll(middle);
        left.addAll(right);

        return left;
    }
}