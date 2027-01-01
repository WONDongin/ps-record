package no_10811;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 바구니 뒤집기 (10811)

로직
- N개의 바구니를 1번부터 N번까지 순서대로 초기화
- M번의 입력을 통해 뒤집을 구간 확인
- 구간의 양쪽 바구니를 교환하며 중앙으로 이동
- 모든 뒤집기 작업이 끝난 후 바구니 순서 출력

핵심 구현
- int 배열을 사용하여 바구니 번호 관리
- while문과 임시 변수 temp를 활용하여 값 교환
- a++와 b--를 통해 탐색 범위 축소
- StringBuilder를 사용하여 출력 문자열 구성

포인트
- 바구니 개수 N과 뒤집기 횟수 M 구분
- 양쪽 바구니만 교환하는 것이 아닌 구간 전체를 뒤집는 문제
- 별도의 배열 생성 없이 기존 배열에서 직접 값 교환

회고
- 투 포인터를 활용하여 구간 뒤집기 구현
- 배열의 인덱스와 실제 저장된 값의 차이 재확인

시간 복잡도: O(N × M)
공간 복잡도: O(N)
*/
public class No10811 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] arr = new int[N + 1];

        // 바구니 번호 초기화
        for (int i = 1; i <= N; i++) {
            arr[i] = i;
        }

        // 지정된 구간의 바구니 순서 뒤집기
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // 양쪽 바구니 교환 후 중앙으로 이동
            while (a < b) {
                int temp = arr[a];
                arr[a] = arr[b];
                arr[b] = temp;

                a++;
                b--;
            }
        }

        StringBuilder sb = new StringBuilder();

        // 최종 바구니 순서 저장
        for (int i = 1; i <= N; i++) {
            sb.append(arr[i]).append(" ");
        }

        System.out.println(sb);
    }
}