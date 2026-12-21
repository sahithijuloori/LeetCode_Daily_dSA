class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        boolean x = true;
        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);
            int y = sb.length();

            if (y > s.length()) {
                return false;
            }

            if (sb.toString().equals(s)) {
                return true;
            }

        }
        return false;
    }
}