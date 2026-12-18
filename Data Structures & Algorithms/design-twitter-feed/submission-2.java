class Twitter {
    private Map<Integer, List<int[]>> twits;
    private Map<Integer, Set<Integer>> followees;
    private int timer;

    public Twitter() {
        this.twits = new HashMap<>();
        this.followees = new HashMap<>();
        this.timer = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        this.twits.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {tweetId, timer++});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();        
        Queue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);

        heapify(maxHeap, this.twits.get(userId));
    

        if (followees.containsKey(userId)) {
            for (int followee : followees.get(userId)) {
                heapify(maxHeap, this.twits.get(followee));
            }
        }

        while (!maxHeap.isEmpty() && res.size() < 10) {
            res.add(maxHeap.poll()[0]);
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        this.followees.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        this.followees.get(followerId).remove(followeeId);
    }

    private void heapify(Queue<int[]> heap, List<int[]> list) {
        if (list == null) return;

        for (int[] pair : list) {
            heap.offer(pair);
        }
    }
}

/**
etNewsFeed", [2], "follow", [1, 2], "getNewsFeed", [1], "getNewsFeed", [2], "unfollow", [1, 2], "getNewsFeed", [1]
    p       p       g(1)        g(2)        f(1, 2) g(1)            g(2)    uf(1, 2)    g(1)
    1:10    2:20    1 -> [10]   2-> [20]            1->[20, 10]    2->[20]              1 -> [10]
    
map [1: [10,0   30,3]    2: 20,1]
followees:  [1: [2]] -> one follows two -> one sees all two's posts
*/
