class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();

        int i = 0;

        while (i < s.length()) {
            char ch = s.charAt(i);
            str.append(ch);

            if (i + 1 < s.length()) {
                int num = s.charAt(i + 1) - '0';
                str.append((char)(ch + num));
            }

            i += 2;
        }

        return str.toString();
    }
}