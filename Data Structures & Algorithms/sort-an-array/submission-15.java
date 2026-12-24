class Solution {
    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length < 2) {
            return nums;
        }

        int n = nums.length;
        int[] temp = new int[n];

        // Инвертируем старший (знаковый) бит: отрицательные числа станут меньше положительных
        // при беззнаковом сравнении
        for (int i = 0; i < n; i++) {
            nums[i] ^= 0x80000000;
        }

        // 4 прохода по 8 бит (256 корзин)
        for (int shift = 0; shift < 32; shift += 8) {
            int[] count = new int[256];

            for (int num : nums) {
                count[(num >>> shift) & 0xFF]++;
            }

            // Префиксные суммы для вычисления позиций
            for (int i = 1; i < 256; i++) {
                count[i] += count[i - 1];
            }

            // Идем с конца, чтобы сохранить стабильность сортировки
            for (int i = n - 1; i >= 0; i--) {
                int bucket = (nums[i] >>> shift) & 0xFF;
                temp[--count[bucket]] = nums[i];
            }

            // Меняем ссылки на массивы без копирования
            int[] swap = nums;
            nums = temp;
            temp = swap;
        }

        // Возвращаем знаковый бит обратно
        for (int i = 0; i < n; i++) {
            nums[i] ^= 0x80000000;
        }

        return nums;
    }
}
