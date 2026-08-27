class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {

        Set<String> set = new HashSet<>(wordDict);

        Map<Integer, List<String>> map = new HashMap<>();

        return solve(s, set, 0, map);
    }

    public static List<String> solve(
            String s,
            Set<String> set,
            int index,
            Map<Integer, List<String>> map) {

        // Base case
        if (index == s.length()) {
            List<String> base = new ArrayList<>();
            base.add("");
            return base;
        }

        // Already calculated
        if (map.containsKey(index)) {
            return map.get(index);
        }

        List<String> result = new ArrayList<>();

        for (int j = index + 1; j <= s.length(); j++) {

            String word = s.substring(index, j);

            if (set.contains(word)) {

                List<String> rest = solve(s, set, j, map);

                for (String sentence : rest) {

                    if (sentence.isEmpty()) {
                        result.add(word);
                    } else {
                        result.add(word + " " + sentence);
                    }
                }
            }
        }

        map.put(index, result);

        return result;
    }
}