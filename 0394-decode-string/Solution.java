import java.util.*;

class Solution {
    public String decodeString(String s) {
        Deque<int[]> frames = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) count = count * 10 + ch - '0';
            else if (ch == '[') {
                frames.push(new int[]{out.length(), count});
                count = 0;
            } else if (ch == ']') {
                int[] frame = frames.pop();
                if (frame[1] > 1) {
                    String block = out.substring(frame[0]);
                    for (int i = 1; i < frame[1]; i++) out.append(block);
                }
            } else out.append(ch);
        }
        return out.toString();
    }
}
