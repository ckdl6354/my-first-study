//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/42577
import java.util.*;
class Solution {
    public boolean solution(String[] phone_book) {
        HashMap<String, Integer> list = new HashMap<>(); // 빠른 검색을 위해 전화번호를 담을 HashMap 생성
        for (int i = 0; i < phone_book.length; i++) {  //phon_book의 모든 전화번호를 HashMap에 전부넣는다
            list.put(phone_book[i], 1);
        }
        for (String str : list.keySet()) { // HashMap에서 전화번호를 하나씩 꺼내 str에 넣는다.
            for (int j = 1; j < str.length(); j++) { // 자기 자신 전체 길이는 빼고, 앞에서부터 자를 글자 수(j)를 1씩 늘린다.
                if (list.containsKey(str.substring(0, j))) { // 앞에서부터 j글자만큼 자른 조각이 HashMap에 이미 있으면 false반환
                    return false;
                }
            }
        }
        return true;
    }
}

//같은문제 다른풀이

import java.util.*;
class Solution {
    public boolean solution(String[] banned_words, String[] chat_words) {
        HashSet<String> list = new HashSet<>();
        for (int i = 0; i < banned_words.length; i++) {
            list.add(banned_words[i]);
        }
        for (String str : chat_words) {
            for (int j = 1; j <= str.length(); j++) { //1글자부터 전체길이까지 자르기
                if (list.contains(str.substring(0, j))) { // 자른 앞부분이 금지어 목록에있으면 false
                    return false;
                }
            }
        }

        return true;
    }
}
