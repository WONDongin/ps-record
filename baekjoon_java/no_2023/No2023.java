package no_2023;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/*
문제: 신기한 소수

로직
- 첫 자리를 2, 3, 5, 7로 정하고 한 자리씩 붙인다.
- 새로 만든 수가 소수일 때만 탐색을 이어 간다.

핵심 구현
- 두 번째 자리부터는 1, 3, 7, 9만 붙인다.
- 후보의 제곱근 이하 홀수로 나누어 소수인지 판정한다.

포인트
- 각 자리의 후보를 오름차순으로 탐색해 결과를 정렬 순서대로 모은다.
- 목표 자릿수에 도달하면 결과에 추가하고 해당 탐색을 끝낸다.

회고
- 접두사가 합성수인 시점에 가지를 잘라 불필요한 후보를 만들지 않았다.
*/
public class No2023 {
    public class Main {
        private static final int[] FIRST_DIGITS = {2, 3, 5, 7};
        private static final int[] NEXT_DIGITS = {1, 3, 7, 9};

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int targetLength = Integer.parseInt(reader.readLine());
            StringBuilder answer = new StringBuilder();

            for (int digit : FIRST_DIGITS) {
                search(digit, 1, targetLength, answer);
            }
            System.out.print(answer);
        }

        private static void search(int prefix, int length, int targetLength,
                                   StringBuilder answer) {
            if (length == targetLength) {
                answer.append(prefix).append('\n');
                return;
            }

            for (int digit : NEXT_DIGITS) {
                int candidate = prefix * 10 + digit;
                if (isPrime(candidate)) {
                    search(candidate, length + 1, targetLength, answer);
                }
            }
        }

        private static boolean isPrime(int number) {
            for (int divisor = 3; divisor * divisor <= number; divisor += 2) {
                if (number % divisor == 0) {
                    return false;
                }
            }
            return true;
        }
    }
}
