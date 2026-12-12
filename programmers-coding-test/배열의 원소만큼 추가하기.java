//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/181861
import java.util.ArrayList;
class Solution {
    public int[] solution(int[] arr) {
       ArrayList<Integer> list =  new ArrayList<>();
        for(int a:arr){
            for(int i=0;i<a;i++){
            list.add(a);
            }
        }
        int [] answer = new int[list.size()];
        for(int i=0;i<list.size();i++){
        answer[i] = list.get(i);
        }
    return answer;
    }

import java.util.*;
class Solution {
    public int[] solution(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int a : arr) {
            if (a % 2 == 0) { // 짝수일때 list에 두번추가
                list.add(a);
                list.add(a);
            } else { // 짝수가 아닐때 list에 한번추가
                list.add(a);
            }
        }
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i); // answer 배열에 list를 하나씩 대입
        }
        
        return answer;
    }
}
