package no_20529;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/*
문제: 가장 가까운 세 사람의 심리적 거리 (20529)

로직
- 테스트 케이스별 학생 수와 MBTI 배열 입력
- 학생 수가 33명 이상이면 비둘기집 원리에 따라 0 출력
- 32명 이하이면 3중 반복문을 활용해 세 사람의 조합 탐색
- 세 사람 사이의 심리적 거리 합산 및 최솟값 갱신

핵심 구현
- split()을 활용한 MBTI 문자열 배열 생성
- charAt()을 활용한 MBTI 문자별 비교
- distance() 메서드로 두 사람의 심리적 거리 계산
- Math.min()을 활용한 최솟값 갱신

포인트
- MBTI 유형은 총 16가지
- 33명 이상이면 동일한 MBTI 유형이 최소 3명 존재
- Integer.MAX_VALUE로 최솟값 변수 초기화
- 반복문의 시작 위치를 조정해 중복 조합 방지

회고
- 비둘기집 원리를 활용해 3중 반복문의 시간 초과 문제 해결
- 거리 계산 로직을 별도 메서드로 분리해 가독성 확보
- 현재 거리와 최솟값을 별도 변수로 관리하는 방식 학습
*/

public class No20529 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //  테스트 케이스의 수
        int T = Integer.parseInt(br.readLine());


        for(int i = 0; i < T; i++){
            // 학생의 수
            int N = Integer.parseInt(br.readLine());
            // 각 학생의 MBTI 성격 유형
            String[] mbti = br.readLine().split(" ");
            int result = Integer.MAX_VALUE;

            if (N > 32) {
                System.out.println(0);
                continue;
            }

            for (int a = 0; a < N - 2; a++) {
                for (int b = a + 1; b < N - 1; b++) {
                    for (int c = b + 1; c < N; c++) {

                        // 세 사람의 심리적 거리 합산
                        int sum  = distance(mbti[a], mbti[b]) + distance(mbti[b], mbti[c]) + distance(mbti[a], mbti[c]);
                        // Math.min()을 활용한 최솟값 갱신
                        result = Math.min(result, sum);
                    }
                }
            }

            System.out.println(result);
        }
    }

    static int distance(String a, String b) {
        int count = 0;

        for (int i = 0; i < 4; i++) {
            // charAt(i)를 활용해 문자 비교
            // 서로 다르면 count 증가
            if(a.charAt(i) != b.charAt(i)){
                count++;
            }
        }

        return count;
    }
}
