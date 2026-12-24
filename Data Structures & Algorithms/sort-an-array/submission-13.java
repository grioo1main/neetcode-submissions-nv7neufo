class Solution {
    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length < 2) {
            return nums;
        }

        // Находим реальные границы массива, чтобы не гонять цикл по всем 100 001 элементам,
        // если числа в тесте лежат в узком диапазоне
        int min = nums[0];
        int max = nums[0];
        for (int num : nums) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        int range = max - min + 1;
        int[] count = new int[range];

        // Подсчитываем частоту каждого числа
        for (int num : nums) {
            count[num - min]++;
        }

        // Записываем отсортированные числа обратно в исходный массив
        int index = 0;
        for (int i = 0; i < range; i++) {
            int freq = count[i];
            int val = i + min;
            while (freq-- > 0) {
                nums[index++] = val;
            }
        }

        return nums;
    }
}
