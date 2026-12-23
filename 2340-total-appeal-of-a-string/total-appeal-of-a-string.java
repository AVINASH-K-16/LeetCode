
class Solution {
    public long appealSum(String s) {

        int n = s.length();
        int[] last = new int[26];

        // Initialize previous occurrences to -1
        java.util.Arrays.fill(last, -1);
        long total = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';
            int contribution = i - last[index];
            total += (long) contribution * (n - i);
            last[index] = i;
        }

        return total;
    }
}
