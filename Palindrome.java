import java.util.HashMap;
import java.util.Map;

class Palindrome {
    public boolean isPalindrome(int x) {
    Map<Integer, Integer> pal = new HashMap<>();
    for(int i = 0; i < String.valueOf(x).length(); i++) {
        int digit = x % 10;
        pal.put(digit, i);
        x /= 10;

        return pal.equals(pal);
    }
    // for(int m : x) {
    //     if(pal.containsKey(m)) {
    //         return true;
    //     } else {
    //         return false;
    //     }

    return false;
    }
}