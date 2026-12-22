class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();

        int left = s.length() - 1;
        int rigth = s.length() - 1;

        while (left >= 0) {
            while (left >= 0 && s.charAt(left) == ' ') left--;

            if (left < 0)
                break;
            rigth = left;

            while (!(left - 1 < 0 || s.charAt(left - 1) == ' ')) left--;

            if (sb.length() > 0)
                sb.append(' ');

            sb.append(s.substring(left, rigth + 1));
            left--;
        }

        return sb.toString();
    }
}
