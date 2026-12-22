//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/12906?language=java
import java.util.*;
public class Solution {
    public int[] solution(int[] arr) {
        List<Integer> list = new ArrayList<>();
        int prev = -1;
        for (int num : arr) { 
            if (num != prev) { //num이 prev와 같지 않으면 list에 추가하고 prev 값을 num으로 변경
                list.add(num);
                prev = num;
            }
        }
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i); //answer에 list에있는값 하나씩 담기
        }
        return answer;
    }
}
//================== 비슷한 문제 추가풀이 ===============
class Solution {
    public String solution(String s) {
        char prev = ' ';
        List<Character> list = new ArrayList<>();
        for (char ch : s.toCharArray()) {
            if (ch != prev) {
                list.add(ch);
                prev = ch;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : list) {
            sb.append(ch);
        }        
        return sb.toString();
    }
}
