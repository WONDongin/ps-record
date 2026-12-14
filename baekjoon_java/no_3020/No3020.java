package no_3020;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 개똥벌레

로직
- 석순과 종유석을 길이별로 세고, 각 길이 이상인 장애물 수를 구한다.
- 모든 비행 높이에서 만나는 장애물 수를 계산해 최솟값과 해당 높이 수를 구한다.

핵심 구현
- 입력을 두 줄씩 읽어 석순과 종유석의 빈도 배열에 기록한다.
- 두 배열을 뒤에서부터 누적해 높이별 충돌 수를 상수 시간에 계산한다.

포인트
- 바닥에서 h번째 구간의 충돌 조건은 석순 길이 h 이상, 종유석 길이 H - h + 1 이상이다.
- 새 최솟값을 찾으면 높이 수를 1로 초기화하고, 최솟값과 같으면 1 증가시킨다.

회고
- 장애물을 길이별로 집계하면 높이마다 모든 장애물을 순회하는 비용을 줄일 수 있다.
- 가장 낮은 구간과 가장 높은 구간을 확인하면 종유석의 충돌 조건을 검증하기 쉽다.
*/
public class No3020 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            int obstacleCount = Integer.parseInt(tokens.nextToken());
            int caveHeight = Integer.parseInt(tokens.nextToken());

            int[] bottomCounts = new int[caveHeight + 1];
            int[] topCounts = new int[caveHeight + 1];

            for (int pair = 0; pair < obstacleCount / 2; pair++) {
                int bottomLength = Integer.parseInt(reader.readLine());
                int topLength = Integer.parseInt(reader.readLine());
                bottomCounts[bottomLength]++;
                topCounts[topLength]++;
            }

            for (int length = caveHeight - 1; length >= 1; length--) {
                bottomCounts[length] += bottomCounts[length + 1];
                topCounts[length] += topCounts[length + 1];
            }

            int minBroken = obstacleCount;
            int bestHeightCount = 0;
            for (int height = 1; height <= caveHeight; height++) {
                int broken = bottomCounts[height] + topCounts[caveHeight - height + 1];
                if (broken < minBroken) {
                    minBroken = broken;
                    bestHeightCount = 1;
                } else if (broken == minBroken) {
                    bestHeightCount++;
                }
            }

            System.out.println(minBroken + " " + bestHeightCount);
        }
    }
}
