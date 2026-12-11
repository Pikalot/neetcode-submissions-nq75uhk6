class PrefixTree {
    String word;
    PrefixTree[] children;

    public PrefixTree() {
        this.word = null;
        this.children = new PrefixTree[26];     
    }

    public void insert(String word) {
        PrefixTree curr = this;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';

            if (curr.children[idx] == null) curr.children[idx] = new PrefixTree();
            curr = curr.children[idx];
        }
        curr.word = word;
    }

    public boolean search(String word) {
        PrefixTree curr = this;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';

            if (curr.children[idx] == null) return false;
            curr = curr.children[idx];
        }

        return (curr.word != null && curr.word.equals(word));
    }

    public boolean startsWith(String prefix) {
                PrefixTree curr = this;

        for (char c : prefix.toCharArray()) {
            int idx = c - 'a';

            if (curr.children[idx] == null) return false;
            curr = curr.children[idx];
        }

        return true;
    }
}
