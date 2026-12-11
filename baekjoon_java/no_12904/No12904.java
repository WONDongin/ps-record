package no_12904;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/*
문제: A와 B

로직
- 목표 문자열 T의 마지막 문자를 보고 직전 연산을 역으로 적용한다.
- 남은 길이가 시작 문자열 S와 같아지면 두 문자열을 비교한다.

핵심 구현
- 양 끝 인덱스와 방향 변수로 현재 문자열을 표현한다.
- 현재 방향에서 마지막 문자를 제거하고, 그 문자가 B라면 방향을 바꾼다.

포인트
- 문자열을 실제로 뒤집지 않고 방향만 바꾼다.
- 마지막 비교도 현재 방향에 맞춰 진행한다.

회고
- 마지막 문자로 이전 상태를 하나로 정할 수 있어 가능한 연산을 모두 탐색할 필요가 없다.
*/
public class No12904 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String source = reader.readLine();
            String target = reader.readLine();

            System.out.println(canTransform(source, target) ? 1 : 0);
        }

        private static boolean canTransform(String source, String target) {
            int left = 0;
            int right = target.length() - 1;
            boolean reversed = false;

            while (right - left + 1 > source.length()) {
                char last;
                if (reversed) {
                    last = target.charAt(left++);
                } else {
                    last = target.charAt(right--);
                }

                if (last == 'B') {
                    reversed = !reversed;
                }
            }

            for (int index = 0; index < source.length(); index++) {
                int targetIndex = reversed ? right - index : left + index;
                if (source.charAt(index) != target.charAt(targetIndex)) {
                    return false;
                }
            }
            return true;
        }
    }
}
