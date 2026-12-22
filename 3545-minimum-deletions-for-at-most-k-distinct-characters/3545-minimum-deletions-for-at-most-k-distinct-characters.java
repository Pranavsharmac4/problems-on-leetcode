class Solution {
    public int minDeletion(String s, int k) {
        int[] counts = new int[26];
        for (char c : s.toCharArray())
            counts[c - 'a']++;

        Arrays.sort(counts);
        return Arrays.stream(counts, 0, 26 - k).sum();
    }
}