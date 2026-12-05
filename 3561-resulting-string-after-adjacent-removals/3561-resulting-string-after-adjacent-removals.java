class Solution {
    // the two neighbours of every letter
    private static final String[] NEAR = new String[128];
    static {
        for (int i = 0; i < 26; i++)
            NEAR['a' + i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
    }

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder(" ");
        for (char ch : s.toCharArray())
            if (NEAR[ch].indexOf(stack.charAt(stack.length() - 1)) >= 0)
                stack.setLength(stack.length() - 1);
            else
                stack.append(ch);
        return stack.substring(1);
    }
}