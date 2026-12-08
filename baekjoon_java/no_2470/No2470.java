package no_2470;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
/*
문제: 두 용액

로직
- 특성값을 오름차순으로 정렬하고 배열의 양 끝에 포인터를 둔다.
- 두 값의 합이 0에 더 가까우면 현재 쌍을 저장한다.

핵심 구현
- 합이 음수면 왼쪽 포인터를 오른쪽으로 이동하고, 양수면 오른쪽 포인터를 왼쪽으로 이동한다.
- 합이 0인 쌍을 찾으면 탐색을 종료한다.

포인트
- 왼쪽 인덱스가 오른쪽 인덱스보다 작을 때만 검사해 서로 다른 두 용액을 고른다.
- 정렬된 배열에서 선택한 두 값을 오름차순으로 출력한다.

회고
- 정렬 후 합의 부호를 이용하면 더 좋은 답이 나올 수 없는 후보를 한 번에 제외할 수 있다.
*/
public class No2470 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int count = Integer.parseInt(reader.readLine());
            int[] values = new int[count];
            StringTokenizer tokens = new StringTokenizer(reader.readLine());

            for (int index = 0; index < count; index++) {
                values[index] = Integer.parseInt(tokens.nextToken());
            }
            Arrays.sort(values);

            int left = 0;
            int right = count - 1;
            int bestLeft = values[left];
            int bestRight = values[right];
            long closestDistance = Long.MAX_VALUE;

            while (left < right) {
                long sum = (long) values[left] + values[right];
                long distance = Math.abs(sum);
                if (distance < closestDistance) {
                    closestDistance = distance;
                    bestLeft = values[left];
                    bestRight = values[right];
                }

                if (sum == 0) {
                    break;
                }
                if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }

            System.out.println(bestLeft + " " + bestRight);
        }
    }
}
