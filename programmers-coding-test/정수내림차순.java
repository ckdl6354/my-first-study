//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/12933
import java.util.Arrays;
import java.util.Collections;

class Solution {
    public long solution(long n) {
        String str = Long.toString(n); //문자형 str에 n을 넣는다.
        String[] arr = str.split(""); 
      //문자열 str을 한글자씩 쪼개서 문자열 배열 arr에 나눠 담는다.
        
        Arrays.sort(arr, Collections.reverseOrder()); // arr의 배열 내림차순으로 정렬
         
        String result = String.join("", arr); // arr안에 문자를 길게 이어 붙임
        return Long.parseLong(result); // 문자형 result를 Long타입으로 변환
    }
}
//같은 문제 추가풀이
import java.util.Arrays;
class Solution {
    public long solution(long n) {
        String str = Long.toString(n); 
        String[] arr = str.split("");
        Arrays.sort(arr); //arr의 배열 오름차순 정렬
        for (int i = 0; i < arr.length; i++) { 
            if (!arr[i].equals("0")) { //arr[i]가 "0"이 아닐때 arr[0]과 arr[i]의 자리를바꿈
                String temp = arr[0]; //arr[0]의 값을 임시 변수 temp에 보관
                arr[0] = arr[i];     //arr[0]자리에 arr[i] 값을 넣음
                arr[i] = temp;      //arr[i] 자리에 보관해둔 temp값을 넣음
                break;
            }
        } 
        String result = String.join("", arr);
        return Long.parseLong(result);
    }
}
