class PrefixTree {
    boolean eow;
    PrefixTree[] children;

    public PrefixTree() {
        this.eow = false;
        this.children = new PrefixTree[26];     
    }

    public void insert(String word) {
        PrefixTree curr = this;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) curr.children[idx] = new PrefixTree();
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public boolean search(String word) {
        PrefixTree curr = this;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) return false;
            curr = curr.children[idx];
        }
        return curr.eow;
    }

    public boolean startsWith(String prefix) {
        PrefixTree curr = this;

        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if (curr.children[idx] == null) return false;
            curr = curr.children[idx];
        }
        return true;
    }
}
