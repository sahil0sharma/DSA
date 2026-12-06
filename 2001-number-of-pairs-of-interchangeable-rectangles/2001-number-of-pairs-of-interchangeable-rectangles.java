
class Solution {
    public long interchangeableRectangles(int[][] rectangles) {

        Map<Double, Integer> map = new HashMap<>();
        long count = 0;

        for (int i = 0; i < rectangles.length; i++) {

            double ratio = (double) rectangles[i][0] / rectangles[i][1];

            if (map.containsKey(ratio)) {
                count += map.get(ratio);
            }

            map.put(ratio, map.getOrDefault(ratio, 0) + 1);
        }

        return count;
    }
}
