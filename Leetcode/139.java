package Leetcode;

import java.util.List;

class Solution {
    public static boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        if (n <= 0) {
            return false;
        }

        Trie root = new Trie();
        for (String word : wordDict) {
            root.insert(word);
        }

        // dp[i] = true => can make substring [0,i] of "s" using wordDict
        boolean[] dp = new boolean[n];

        // using 1 word only
        for (int r = 0; r < n; r++) {
            String subS = s.substring(0, r + 1); // since substring take [l, r)
            if (root.find(subS) > 0) {
                dp[r] = true;
            }
        }

        // using multiple words
        for (int r = 0; r < n; r++) {
            for (int l = 1; l <= r; l++)
                if (dp[l - 1]) { // the [0, l-1] substring can be created
                    String subS = s.substring(l, r + 1);
                    if (root.find(subS) > 0) {
                        dp[r] = true;
                    }
                }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        String s = "catsandog";
        java.util.List<String> wordDict = new java.util.ArrayList<>(
                java.util.Arrays.asList("cats", "dog", "sand", "and", "cat"));

        System.out.println(Solution.wordBreak(s, wordDict));
    }
}

class Trie {
    final public int ALPHABET_SIZE = 26;
    public Trie[] children = new Trie[ALPHABET_SIZE]; // lower case letters
    int counter;

    Trie() {
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            children[i] = null;
            counter = 0;
        }
    }

    public void insert(String s) {
        Trie p = this;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (p.children[c - 'a'] == null) {
                p.children[c - 'a'] = new Trie();
            }
            p = p.children[c - 'a'];
        }
        p.counter += 1;
    }

    public int find(String s) {
        Trie p = this;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (p.children[c - 'a'] == null) {
                return 0;
            }
            p = p.children[c - 'a'];
        }
        return p.counter;
    }
}