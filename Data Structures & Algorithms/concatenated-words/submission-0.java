public class Solution {
    private Map<String, Boolean> dp;

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> wordSet = new HashSet<>(Arrays.asList(words));
        List<String> res = new ArrayList<>();
        dp = new HashMap<>();

        for (String w : words) {
            if (dfs(w, wordSet)) {
                res.add(w);
            }
        }
        return res;
    }

    private boolean dfs(String word, Set<String> wordSet) {
        if (dp.containsKey(word)) {
            return dp.get(word);
        }

        for (int i = 1; i < word.length(); i++) {
            String prefix = word.substring(0, i);
            String suffix = word.substring(i);

            if ((wordSet.contains(prefix) && wordSet.contains(suffix)) ||
                (wordSet.contains(prefix) && dfs(suffix, wordSet))) {
                dp.put(word, true);
                return true;
            }
        }
        dp.put(word, false);
        return false;
    }
}