class Solution {
    public String largestNumber(int[] cost, int target) {
        HashMap<Integer, String> map = new HashMap<>();

        String ans = helper(cost, target, map);

        return ans.equals("#") ? "0" : ans;
    }

    String helper(int[] cost, int target, HashMap<Integer, String> map) {

        if (target == 0) {
            return "";
        }

        if (target < 0) {
            return "#";
        }

        if (map.containsKey(target)) {
            return map.get(target);
        }

        String max = "#";

        for (int j = 0; j < cost.length; j++) {

            String result = helper(cost, target - cost[j], map);

            if (result.equals("#")) {
                continue;
            }

            String current = (j + 1) + result;

            if (max.equals("#") ||
                current.length() > max.length() ||
                (current.length() == max.length() &&
                 current.compareTo(max) > 0)) {

                max = current;
            }
        }

        map.put(target, max);

        return max;
    }
}