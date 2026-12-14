package no_13164;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
/*
문제: 행복 유치원

로직
- 키순으로 주어진 원생들의 인접한 키 차이를 구한다.
- 가장 큰 차이 K-1개를 조 경계로 두고 남은 차이를 더한다.

핵심 구현
- 직전 키만 유지하면서 인접한 키 차이 배열을 만든다.
- 차이 배열을 오름차순으로 정렬한 뒤 앞에서 N-K개를 합산한다.

포인트
- 한 조의 최대 키와 최소 키 차이는 조 내부의 인접한 키 차이 합과 같다.
- K개의 조를 만들면 경계 K-1개를 기준으로 전체 비용에서 해당 차이가 빠진다.

회고
- 조를 직접 구성하는 문제를 조 내부에 남길 간격을 고르는 문제로 바꿨다.
*/
public class No13164 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer header = new StringTokenizer(reader.readLine());
            int studentCount = Integer.parseInt(header.nextToken());
            int groupCount = Integer.parseInt(header.nextToken());

            StringTokenizer heights = new StringTokenizer(reader.readLine());
            int[] gaps = new int[studentCount - 1];
            int previousHeight = Integer.parseInt(heights.nextToken());

            for (int i = 0; i < gaps.length; i++) {
                int currentHeight = Integer.parseInt(heights.nextToken());
                gaps[i] = currentHeight - previousHeight;
                previousHeight = currentHeight;
            }

            Arrays.sort(gaps);

            int minimumCost = 0;
            for (int i = 0; i < studentCount - groupCount; i++) {
                minimumCost += gaps[i];
            }

            System.out.println(minimumCost);
        }
    }
}
