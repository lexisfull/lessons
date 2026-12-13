package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateLetters {
    public String removeDuplicateLetters(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Set<Character> unique = new HashSet<>();
        char minChar = s.charAt(s.length() - 1);
        for (int i = s.length() - 1; i >= 0; i--) {
            char currentChar = s.charAt(i);
        }

        return null;
    }
}
