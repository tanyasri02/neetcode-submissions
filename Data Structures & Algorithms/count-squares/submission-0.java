class CountSquares {

    HashMap<Integer, HashMap<Integer, Integer>> map;

    public CountSquares() {
        map = new HashMap<>();
    }

    public void add(int[] point) {
        int x = point[0];
        int y = point[1];

        map.putIfAbsent(x, new HashMap<>());

        HashMap<Integer, Integer> temp = map.get(x);

        temp.put(y, temp.getOrDefault(y, 0) + 1);
    }

    public int count(int[] point) {
        int x = point[0];
        int y = point[1];

        int ans = 0;

        if (!map.containsKey(x))
            return 0;

        HashMap<Integer, Integer> sameX = map.get(x);

        for (int y2 : sameX.keySet()) {

            int d = y2 - y;

            if (d == 0)
                continue;

            int x1 = x + d;
            int x2 = x - d;

            ans += sameX.get(y2)* getCount(x1, y)*getCount(x1, y2);
            ans += sameX.get(y2)*getCount(x2, y)*getCount(x2, y2);
        }

        return ans;
    }

    public int getCount(int x, int y) {
        if (!map.containsKey(x))
            return 0;

        return map.get(x).getOrDefault(y, 0);
    }
}