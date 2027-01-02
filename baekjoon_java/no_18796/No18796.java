package no_18796;
import java.io.*;
import java.util.*;
import java.math.*;
/*
문제: 이동하기 4

로직
- 배열 A, B의 인접한 원소 간 차분 계산
- 차분의 평균 기울기가 오름차순을 유지하도록 인접 블록 병합
- 두 배열의 블록 기울기를 비교하여 이동 순서 결정
- 현재 위치의 이동 비용과 블록 길이를 곱하여 누적

핵심 구현
- Blocks 클래스를 통해 블록별 차분 합과 길이 관리
- 이전 블록의 평균 기울기가 현재 블록보다 크면 병합
- 교차 곱셈을 활용하여 실수 연산 없이 기울기 비교
- 투 포인터를 활용하여 두 배열의 블록을 순차적으로 처리
- long 자료형을 사용하여 정수 오버플로우 방지

포인트
- 일반적인 DP 방식으로 접근하면 O(N × M)의 시간 복잡도 발생
- 하단 볼록 껍질의 성질을 활용하여 이동 구간을 블록 단위로 관리
- 그리디 알고리즘을 통해 평균 기울기가 작은 블록부터 처리
- 전체 시간 복잡도를 O(N + M)으로 최적화

회고
- 격자 이동 문제를 기울기 비교 문제로 변환하여 해결
- 블록 병합과 그리디 알고리즘을 결합한 최적화 방식 학습
- 교차 곱셈을 활용한 정확한 기울기 비교 방식 학습
*/
public class No18796 {
    public class Main {

        static final FastScanner in = new FastScanner();

        // 빠른 입력 처리를 위한 입력 클래스
        static class FastScanner {
            private final byte[] buffer = new byte[1 << 16];
            private int ptr;
            private int len;

            int read() throws IOException {
                if (ptr >= len) {
                    len = System.in.read(buffer);
                    ptr = 0;

                    if (len <= 0) return -1;
                }

                return buffer[ptr++];
            }

            String next() throws IOException {
                int c;

                do {
                    c = read();
                } while (c <= 32 && c != -1);

                StringBuilder s = new StringBuilder();

                while (c > 32) {
                    s.append((char) c);
                    c = read();
                }

                return s.toString();
            }

            long nextLong() throws IOException {
                int c;

                do {
                    c = read();
                } while (c <= 32 && c != -1);

                boolean neg = c == '-';

                if (neg) c = read();

                long x = 0;

                while (c >= '0' && c <= '9') {
                    x = x * 10 + c - '0';
                    c = read();
                }

                return neg ? -x : x;
            }

            int nextInt() throws IOException {
                return (int) nextLong();
            }

            double nextDouble() throws IOException {
                return Double.parseDouble(next());
            }
        }

        // 차분과 평균 기울기를 관리하는 블록 클래스
        static class Blocks {

            long[] sum; // 블록별 차분 합
            int[] len;  // 블록별 이동 구간 수
            int n;      // 생성된 블록 개수

            Blocks(long[] a) {
                sum = new long[a.length];
                len = new int[a.length];

                for (int i = 1; i < a.length; i++) {

                    // 인접한 원소의 차분으로 블록 생성
                    sum[n] = a[i] - a[i - 1];
                    len[n++] = 1;

                    // 평균 기울기가 비내림차순이 되도록 블록 병합
                    while (n >= 2 &&
                            sum[n - 2] * len[n - 1] >
                                    sum[n - 1] * len[n - 2]) {

                        n--;

                        sum[n - 1] += sum[n];
                        len[n - 1] += len[n];
                    }
                }
            }
        }

        public static void main(String[] args) throws Exception {

            int n = in.nextInt();
            int m = in.nextInt();

            // 행과 열에 따른 이동 비용 배열
            long[] a = new long[n + 1];
            long[] b = new long[m + 1];

            for (int i = 0; i <= n; i++) {
                a[i] = in.nextLong();
            }

            for (int i = 0; i <= m; i++) {
                b[i] = in.nextLong();
            }

            // 각 배열의 차분을 블록 단위로 구성
            Blocks x = new Blocks(a);
            Blocks y = new Blocks(b);

            int i = 0, j = 0; // 블록 탐색 포인터
            int r = 0, c = 0; // 현재 이동 위치

            long ans = 0;

            // 두 배열의 모든 블록 처리
            while (i < x.n || j < y.n) {

                // 교차 곱셈을 통한 평균 기울기 비교
                if (j == y.n || (i < x.n &&
                        x.sum[i] * y.len[j] <=
                                y.sum[j] * x.len[i])) {

                    // A 블록 선택 및 아래쪽 이동
                    int z = x.len[i++];

                    ans += z * b[c];
                    r += z;

                } else {

                    // B 블록 선택 및 오른쪽 이동
                    int z = y.len[j++];

                    ans += z * a[r];
                    c += z;
                }
            }

            // 최소 이동 비용 출력
            System.out.println(ans);
        }
    }
}
