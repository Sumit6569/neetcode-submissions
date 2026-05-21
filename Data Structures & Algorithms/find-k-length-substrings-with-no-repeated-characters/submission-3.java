class Solution {
    public int numKLenSubstrNoRepeats(String s, int k) {

        int n = s.length();
        if (k > n) return 0;

        int i = 0, j = 0;
        int count = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        while (j < n) {

            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // shrink if we have repeats
            while (map.get(ch) > 1) {
                char left = s.charAt(i);
                map.put(left, map.get(left) - 1);
                if (map.get(left) == 0) map.remove(left);
                i++;
            }

            // window size < k → keep expanding
            if (j - i + 1 < k) {
                j++;
            }
            // window size = k
            else if (j - i + 1 == k) {

                // check no duplicates
                if (map.size() == k) count++;

                // slide window
                char left = s.charAt(i);
                map.put(left, map.get(left) - 1);
                if (map.get(left) == 0) map.remove(left);

                i++;
                j++;
            }
        }

        return count;
    }
}
