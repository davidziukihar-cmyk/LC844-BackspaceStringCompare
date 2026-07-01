package org.example;

import java.util.Deque;
import java.util.LinkedList;

public class Solution {
    public boolean backspaceCompareStack(String s, String t) {
        char[] ss = s.toCharArray();
        char[] st = t.toCharArray();
        Deque<Character> ds = new LinkedList<>();
        Deque<Character> dt = new LinkedList<>();
        for (char c : ss) {
            if( c == '#') {
                ds.pollLast();
            } else {
                ds.add(c);
            }
        }
        for (char c : st) {
            if( c == '#') {
                dt.pollLast();
            } else {
                dt.add(c);
            }
        }
        return ds.equals(dt);
    }

    public boolean backspaceCompare(String s, String t) {
        int skipS = 0;
        int skipT = 0;
        int i = s.length() - 1;
        int j = t.length() - 1;
        while (i >= 0 || j >= 0) { // While there may be chars in build(S) or build (T)
            while(i >= 0) { // Find position of next possible char in build(S)
                if (s.charAt(i) == '#') {skipS++; i--;}
                else if (skipS > 0) {skipS--; i--;}
                else break;
            }
            while(j >= 0) { // Find position of next possible char in build(T)
                if (t.charAt(j) == '#') {skipT++; j--;}
                else if (skipT > 0) {skipT--; j--;}
                else break;
            }
            // If two actual characters are different
            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) {
                return false;
            }
            // If expecting to compare char vs nothing
            if ((i >= 0) != (j >= 0))
                return false;
            j--;
            i--;
        }
        return true;
    }
}
