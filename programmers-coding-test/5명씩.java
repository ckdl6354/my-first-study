//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/181886
import java.util.ArrayList;
class Solution {
    public String[] solution(String[] names) {      
         ArrayList<String> list = new ArrayList<>();
        for(int i =0;i<names.length;i+=5){
            list.add(names[i]);
        }
        return list.toArray(new String[0]);
    }
}
// 같은 문제 다른풀이
class Solution {
    public String[] solution(String[] names) {
        int size = (names.length % 5 == 0) ? (names.length / 5) : (names.length / 5 + 1);
        String[] answer = new String[size];
        int index = 0;
        for (int i = 0; i < names.length; i += 5) {
            answer[index] = names[i];
            index++;
        }
        return answer;
    }
}
//다시 한번 풀어보기
import java.util.*;
class Solution {
    public String[] solution(String[] boxes,int n) {
    ArrayList<String> list = new ArrayList<>();
        for(int i=0;i<boxes.length;i+=n){
            list.add(boxes[i]);
        }
        return list.toArray(new String[0]);
    }
}
class Solution {
    public String[] solution(String[] boxes,int n) {
    int size = (boxes.length - 1) / n+1; //boxes의 길이에서 1를 뺀 값을 n으로 나눈 후 1를 더함
        String [] answer = new String[size]; // 문자열 배열을 size의 크기만큼 생성
        for(int i=0,idx =0; i<boxes.length;i+=n){ //i,idx 위치를 가르키는 변수 2개 사용
            answer[idx++] = boxes[i]; //answer[idx]에 대입 후 idx 1씩 증가
        }
        return answer;
    }
}
