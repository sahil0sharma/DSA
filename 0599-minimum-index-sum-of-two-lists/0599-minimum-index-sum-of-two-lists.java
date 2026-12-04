
class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {

        Map<String, Integer> map = new HashMap<>();

        // Store restaurant and its index
        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i], i);
        }

        List<String> result = new ArrayList<>();
        int minSum = Integer.MAX_VALUE;

        // Traverse second list
        for (int i = 0; i < list2.length; i++) {

            String restaurant = list2[i];

            if (map.containsKey(restaurant)) {

                int sum = i + map.get(restaurant);

                if (sum < minSum) {
                    minSum = sum;
                    result.clear();
                    result.add(restaurant);
                }
                else if (sum == minSum) {
                    result.add(restaurant);
                }
            }
        }

        return result.toArray(new String[0]);
    }
}
