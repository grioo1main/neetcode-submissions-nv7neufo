class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int sLen = s.length();
        int pLen = p.length();
        if (sLen < pLen) return new ArrayList<>();

        char[] sArr = s.toCharArray();
        char[] pArr = p.toCharArray();
        
        int[] alp = new int[26];
        int counter = 0;
        List<Integer> result = new ArrayList<>();

        for (char c : pArr) {
            if (alp[c - 'a'] == 0) counter++;
            alp[c - 'a']--;
        }

        for (int i = 0; i < pLen; i++) {
            int idx = sArr[i] - 'a';
            alp[idx]++;
            if (alp[idx] == 0) counter--;
        }

        if (counter == 0) result.add(0);

        for (int r = pLen; r < sLen; r++) {
            int leftIdx = sArr[r - pLen] - 'a';
            if (alp[leftIdx] == 0) counter++;
            alp[leftIdx]--;

            int rightIdx = sArr[r] - 'a';
            alp[rightIdx]++;
            if (alp[rightIdx] == 0) counter--;

            if (counter == 0) result.add(r - pLen + 1);
        }

        return result;
    }
}
