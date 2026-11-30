public class Task_28 {
    public static String compressString(String s){
        if(s==null || s.isEmpty()) return "";
        StringBuilder result = new StringBuilder();
        int count = 1;
        for(int i=0; i<s.length(); i++){
            if(i+1<s.length() && s.charAt(i) == s.charAt(i+1)){
                count++;
            }else{
                result.append(s.charAt(i)).append(count);
                count = 1;
            }
        }
        return result.toString();
    }
    public static String decompressString(String s){
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i<s.length()) {
            char letter = s.charAt(i);
            i++;
        
        String numStr = "";
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            numStr += s.charAt(i);
            i++;
        }
        int count = Integer.parseInt(numStr);
        for (int j = 0; j < count; j++) {
            result.append(letter);
        }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String original = "aaabbc";
        String compressString = compressString(original);

        System.out.println("Original:     " + original);
        System.out.println("Compressed:   " + compressString);
        System.out.println("Decompressed: " + decompressString(compressString));
    }
}
