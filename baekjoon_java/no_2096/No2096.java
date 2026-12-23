package no_2096;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 백준 2096번 - 내려가기

로직
- 첫 줄의 세 값을 각 열의 최대·최소 누적 점수로 초기화한다.
- 다음 줄을 읽을 때마다, 해당 열로 이동할 수 있는 이전 줄의 점수만 비교한다.
- 마지막 줄에 도달하면 세 열의 최대 점수 중 가장 큰 값과 최소 점수 중 가장 작은 값을 출력한다.

핵심 구현
- 왼쪽 열은 이전 줄의 왼쪽·가운데 열에서 올 수 있다.
- 가운데 열은 이전 줄의 세 열 모두에서 올 수 있다.
- 오른쪽 열은 이전 줄의 가운데·오른쪽 열에서 올 수 있다.
- 이동 가능한 이전 점수의 최댓값과 최솟값에 현재 칸의 값을 각각 더한다.

포인트
- 같은 줄의 모든 점수는 이전 줄을 기준으로 계산한다.
- 새 점수 6개를 임시 변수에 계산한 뒤 기존 점수를 갱신한다.
- 입력을 한 줄씩 처리해 시간 O(N), 추가 공간 O(1)로 해결한다.

회고
- 각 열에 도착할 수 있는 이전 위치를 기준으로 점화식을 세우니 이동 조건을 코드로 옮기기 쉬웠다.
*/
public class No2096 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());
            int maxLeft = Integer.parseInt(st.nextToken());
            int maxMiddle = Integer.parseInt(st.nextToken());
            int maxRight = Integer.parseInt(st.nextToken());

            int minLeft = maxLeft;
            int minMiddle = maxMiddle;
            int minRight = maxRight;

            for (int row = 1; row < n; row++) {
                st = new StringTokenizer(br.readLine());
                int left = Integer.parseInt(st.nextToken());
                int middle = Integer.parseInt(st.nextToken());
                int right = Integer.parseInt(st.nextToken());

                int nextMaxLeft = Math.max(maxLeft, maxMiddle) + left;
                int nextMaxMiddle = Math.max(Math.max(maxLeft, maxMiddle), maxRight) + middle;
                int nextMaxRight = Math.max(maxMiddle, maxRight) + right;

                int nextMinLeft = Math.min(minLeft, minMiddle) + left;
                int nextMinMiddle = Math.min(Math.min(minLeft, minMiddle), minRight) + middle;
                int nextMinRight = Math.min(minMiddle, minRight) + right;

                maxLeft = nextMaxLeft;
                maxMiddle = nextMaxMiddle;
                maxRight = nextMaxRight;

                minLeft = nextMinLeft;
                minMiddle = nextMinMiddle;
                minRight = nextMinRight;
            }

            int maxScore = Math.max(Math.max(maxLeft, maxMiddle), maxRight);
            int minScore = Math.min(Math.min(minLeft, minMiddle), minRight);

            System.out.println(maxScore + " " + minScore);
        }
    }
}
