package no_10813;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 공 바꾸기 (10813)

로직
- 1번부터 N번까지 바구니에 번호와 동일한 공을 저장
- M번의 교환 명령에 따라 두 바구니의 공을 교환
- 모든 교환이 완료된 후 바구니 순서대로 출력

핵심 구현
- int[] 배열을 사용하여 바구니 상태 관리
- N + 1 크기의 배열을 선언하여 바구니 번호와 인덱스 일치
- 임시 변수 temp를 활용하여 두 원소의 값 교환
- StringBuilder를 활용하여 결과를 한 번에 출력

포인트
- 반복문마다 StringTokenizer를 재생성하여 새로운 입력 처리
- 데이터 크기가 고정되어 있으므로 ArrayList 대신 배열 사용
- 1-based 인덱스를 활용하여 별도의 인덱스 보정 생략

회고
- StringTokenizer의 토큰 소진으로 발생한 오류 해결
- 문제의 데이터 특성에 맞는 자료구조 선택의 중요성 확인
- 배열의 직접 접근을 활용하여 효율적인 교환 로직 구현
*/
public class No10813 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] arr = new int[N + 1];

        // 바구니 초기화
        for (int i = 1; i <= N; i++) {
            arr[i] = i;
        }

        // 바구니 교환
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
        }

        // 결과 저장 및 출력
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= N; i++) {
            sb.append(arr[i]).append(" ");
        }

        System.out.println(sb);
    }
}