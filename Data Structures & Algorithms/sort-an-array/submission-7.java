class Solution {
    private final Random random = new Random();

    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void quickSort(int[] nums, int left, int right) {
        while (left < right) {
            int pivot = nums[left + random.nextInt(right - left)];

            int i = left - 1;
            int j = right + 1;

            while (true) {
                do {
                    i++;
                } while (nums[i] < pivot);

                do {
                    j--;
                } while (nums[j] > pivot);

                if (i >= j) break;

                swap(nums, i, j);
            }

            // Рекурсивно сортируем меньшую часть,
            // большую обрабатываем следующим шагом цикла.
            if (j - left < right - j) {
                quickSort(nums, left, j);
                left = j + 1;
            } else {
                quickSort(nums, j + 1, right);
                right = j;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}