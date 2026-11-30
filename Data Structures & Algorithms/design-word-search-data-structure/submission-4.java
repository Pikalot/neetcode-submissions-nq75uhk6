class WordDictionary {
    private boolean eow;
    private WordDictionary[] children;

    public WordDictionary() {
        this.eow = false;
        this.children = new WordDictionary[26];
    }

    public void addWord(String word) {
        WordDictionary curr = this;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) curr.children[idx] = new WordDictionary();
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public boolean search(String word) {
        return dfs(this, word, 0);
    }

    private boolean dfs(WordDictionary root, String word, int i) {
        WordDictionary curr = root;

        for (int j = i; j < word.length(); j++) {
            char c = word.charAt(j);
            
            if (c == '.') {
                for (WordDictionary child : curr.children) {
                    if (child != null && dfs(child, word, j + 1)) return true;
                }
                return false;
            }
            else {
                int idx = c - 'a';

                if (curr.children[idx] == null) return false;
                curr = curr.children[idx];
            }
        }
        return curr.eow;
    }
}
