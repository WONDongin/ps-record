package no_15989;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/*
문제: 1, 2, 3 더하기 4

로직
- 1, 2, 3을 차례로 고려하며 각 합을 만드는 조합 수를 계산한다.
- 테스트 케이스마다 미리 계산한 값을 출력한다.

핵심 구현
- 합이 0인 초기 상태를 한 가지로 두고 DP를 시작한다.
- 현재 숫자를 하나 더할 수 있는 경우 ways[sum - addend]를 ways[sum]에 더한다.

포인트
- 바깥 반복문에서 사용할 숫자를 늘려 순서만 다른 조합을 한 번만 센다.
- 안쪽 반복문에서 합을 오름차순으로 순회해 같은 숫자를 여러 번 사용할 수 있게 한다.

회고
- 최대 입력값까지 한 번 계산하면 여러 테스트 케이스에 같은 배열을 재사용할 수 있다.
*/
public class No15989 {
    public class Main {
        private static final int MAX_SUM = 10_000;

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int testCount = Integer.parseInt(reader.readLine());

            int[] ways = new int[MAX_SUM + 1];
            ways[0] = 1;
            for (int addend = 1; addend <= 3; addend++) {
                for (int sum = addend; sum <= MAX_SUM; sum++) {
                    ways[sum] += ways[sum - addend];
                }
            }

            StringBuilder output = new StringBuilder();
            for (int test = 0; test < testCount; test++) {
                int number = Integer.parseInt(reader.readLine());
                output.append(ways[number]).append('\n');
            }
            System.out.print(output);
        }
    }
}
