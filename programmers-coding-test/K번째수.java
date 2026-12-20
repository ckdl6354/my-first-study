//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/42748
import java.util.*;
class Solution {
    public int[] solution(int[] array, int[][] commands) {
        // 정답을 담을 정수형 배열을 commands의 길이만큼 생성
        int[] answer = new int[commands.length];

        for (int i = 0; i < commands.length; i++) {
            int start = commands[i][0]; // i번째 명령어의 0번째 값(시작 위치) 꺼내기
            int end = commands[i][1];   // i번째 명령어의 1번째 값(끝 위치) 꺼내기
            int k = commands[i][2];     // i번째 명령어의 2번째 값(뽑을 순서) 꺼내기

            // 자른 숫자들을 담을 temp 배열을 (end - start + 1) 크기로 생성
            int[] temp = new int[end - start + 1];
            for (int j = 0; j < end - start + 1; j++) {
                // array의 (start - 1 + j)번째 인덱스에 있는 값을 temp에 복사
                temp[j] = array[start - 1 + j];
            }
            Arrays.sort(temp); // temp 배열을 오름차순(작은 수 -> 큰 수)으로 정렬
            answer[i] = temp[k - 1]; // 정렬된 temp 배열의 k번째(인덱스 k-1) 값을 answer[i]에 저장
        }
        return answer;
    }
}
// ====================== 같은 방식의 문제 추가풀이 ========================
import java.util.*;
class Solution {
    public int[] solution(int[] numbers, int[][] queries) {
        int[] answer = new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int start = queries[i][0];
            int end = queries[i][1];
            int[] temp = new int[end - start + 1 ];
            for(int j=0;j<end-start+1;j++){
                temp[j] = numbers[start-1+j];
            }
            Arrays.sort(temp);
            answer[i] = temp[temp.length-1]-temp[0];
        }
        return answer;
    }
}
