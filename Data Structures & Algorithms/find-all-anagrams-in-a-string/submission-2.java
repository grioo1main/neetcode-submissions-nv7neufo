class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        if (s.length() < p.length())
            return new ArrayList<>();

        int l = 0;
        int r = p.length() - 1;
        int[] alp = new int[26];
        int counter = 0;
        List<Integer> result = new ArrayList<>();
        for (char i : p.toCharArray()) {
            if (alp[i - 'a'] == 0) {
                counter += 1;
            }
            alp[i - 'a'] -= 1;
        }

        for (int i = 0; i <= r; i++) {
            int idx = s.charAt(i) - 'a';
            alp[idx] += 1;
            if (alp[idx] == 0) {
                counter -= 1;
            }
        }

        while (r < s.length() - 1) {
            if (counter == 0) {
                result.add(l);
            }
            int leftIdx = s.charAt(l) - 'a';
            if (alp[leftIdx] == 0) {
                counter++;
            }
            alp[leftIdx] -= 1;

            int rightIdx = s.charAt(r + 1) - 'a';
            alp[rightIdx] += 1;
            if (alp[rightIdx] == 0) {
                counter--;
            }
            l++;
            r++;
        }

        if (counter == 0) {
            result.add(l);
        }

        return result;
    }
}
