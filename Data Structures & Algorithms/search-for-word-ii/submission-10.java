/**
  ["a", "b",    "c",    "d"],
        d
  ["s", "a",    "a",    "t"],

  ["a", "c",    "k",    "e"],

  ["a", "c",    "d",    "n"]


words = ["bat"  "cat"   "back"  "backend"   "stack"]  

trie    
    [r]
    b       c   s
    a       a   t
    t   c   t   a
        k.t     c
        e       k
        n
        d.t

set back
*/

class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        Set<String> res = new HashSet<>();
        WordTree root = new WordTree();

        for (String s : words) {
            root.insert(s);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                backtrack(res, board, root, i, j, new StringBuilder());
            }
        }
        return new ArrayList<>(res);
    }

    private void backtrack(Set<String> set, char[][] board, WordTree root, int i, int j, StringBuilder path) {
        if (
            i < 0 ||
            j < 0 ||
            i > board.length - 1 ||
            j > board[i].length - 1 ||
            board[i][j] == '.' ||
            root.children[board[i][j] - 'a'] == null
        ) return;

        root = root.children[board[i][j] - 'a'];
        path.append(board[i][j]);
        if (root.eow) set.add(path.toString());

        char temp = board[i][j];
        board[i][j] = '.';
        backtrack(set, board, root, i + 1, j, path);
        backtrack(set, board, root, i - 1, j, path);
        backtrack(set, board, root, i, j + 1, path);
        backtrack(set, board, root, i, j - 1, path);
        board[i][j] = temp;

        path.setLength(path.length() - 1);
    }
}

class WordTree {
    boolean eow;
    WordTree[] children;

    public WordTree() {
        this.eow = false;
        this.children = new WordTree[26];
    }

    public void insert(String word) {
        WordTree curr = this;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) curr.children[idx] = new WordTree();
            curr = curr.children[idx];
        }
        curr.eow = true;
    }
}
