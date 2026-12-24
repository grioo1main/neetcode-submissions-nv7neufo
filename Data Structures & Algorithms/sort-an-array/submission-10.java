class Solution {
    private static final int INSERTION_SORT_THRESHOLD = 16;
    private final Random random = new Random(); // java.util.Random импортирован по умолчанию

    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length < 2) {
            return nums;
        }
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void quickSort(int[] nums, int low, int high) {
        while (high - low > INSERTION_SORT_THRESHOLD) {
            // Заменили ThreadLocalRandom на random
            int pivotIndex = low + random.nextInt(high - low + 1);
            int pivot = nums[pivotIndex];

            int lt = low;
            int i = low;
            int gt = high;

            while (i <= gt) {
                if (nums[i] < pivot) {
                    swap(nums, lt++, i++);
                } else if (nums[i] > pivot) {
                    swap(nums, i, gt--);
                } else {
                    i++;
                }
            }

            if (lt - low < high - gt) {
                quickSort(nums, low, lt - 1);
                low = gt + 1;
            } else {
                quickSort(nums, gt + 1, high);
                high = lt - 1;
            }
        }

        insertionSort(nums, low, high);
    }

    private void insertionSort(int[] nums, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = nums[i];
            int j = i - 1;
            while (j >= low && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
