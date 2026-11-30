public class Task_36 {
    public static void main(String[] args) {
        System.out.println("Longest Substring");
        findLongestSubstring("abcabcbb");
        findLongestSubstring("bbbbb");
        findLongestSubstring("pwwkew");
    }
    public static void findLongestSubstring(String s) {
        int maxLength = 0;
        String longestSub = "";
        for (int i = 0; i < s.length(); i++) {
            String current = "";
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                
                if (current.indexOf(c) != -1) {
                    break;
                }
                current += c;
            }
            if (current.length() > maxLength) {
                maxLength = current.length();
                longestSub = current;
            }
        }
        System.out.println("String: \"" + s + "\" -> Longest: \"" + longestSub + "\" (Length: " + maxLength + ")");
    }

}
