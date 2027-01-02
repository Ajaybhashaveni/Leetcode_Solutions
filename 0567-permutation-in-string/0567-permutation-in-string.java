class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character, Integer> hs = new HashMap<>();

        HashMap<Character, Integer> window = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            hs.put(s1.charAt(i), hs.getOrDefault(s1.charAt(i), 0) + 1);
        }

        int left = 0;

        for (int right = 0; right < s2.length(); right++) {
            window.put(s2.charAt(right), window.getOrDefault(s2.charAt(right), 0) + 1);

            if (right - left + 1 > s1.length()) {
               
                char ch = s2.charAt(left);

                window.put(ch, window.get(ch) - 1);

                if (window.get(ch) == 0) {
                    window.remove(ch);
                }
                left++;
            }
            if(hs.equals(window)){
                return true;
            }

        }

        return false;

    }
}