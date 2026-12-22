class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        StringBuilder sb = new StringBuilder();

        List<String> list = new ArrayList<>(Arrays.asList(s.trim().split("\\s+")));

        for (int i = list.size()-1; i >= 0 ; i--){
            sb.append(list.get(i));
            sb.append(" ");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();


    }
}
