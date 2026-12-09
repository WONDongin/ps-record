package no_15686;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
/*
문제: 치킨 배달

로직
- 각 집과 치킨집 사이의 맨해튼 거리를 미리 계산한다.
- 치킨집을 M개씩 골라 도시의 치킨 거리가 가장 작은 조합을 찾는다.

핵심 구현
- 치킨집 인덱스를 오름차순으로 선택해 같은 조합을 한 번만 검사한다.
- 조합이 완성되면 집마다 선택된 치킨집까지의 최단 거리를 더한다.

포인트
- 치킨집을 추가해도 각 집의 최단 거리는 늘어나지 않으므로 정확히 M개를 고른다.
- 남은 치킨집으로 조합을 완성할 수 있는 범위까지만 반복한다.

회고
- 거리 계산을 조합 탐색 전에 끝내 같은 좌표 차이를 반복해서 계산하지 않는다.
*/
public class No15686 {
    public class Main {
        private static int[][] distances;
        private static int shopCount;
        private static int[] selectedShops;
        private static int bestDistance = Integer.MAX_VALUE;

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            int size = Integer.parseInt(tokens.nextToken());
            int keepCount = Integer.parseInt(tokens.nextToken());

            List<int[]> houses = new ArrayList<>();
            List<int[]> shops = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                tokens = new StringTokenizer(reader.readLine());
                for (int column = 0; column < size; column++) {
                    int cell = Integer.parseInt(tokens.nextToken());
                    if (cell == 1) {
                        houses.add(new int[]{row, column});
                    } else if (cell == 2) {
                        shops.add(new int[]{row, column});
                    }
                }
            }

            shopCount = shops.size();
            distances = new int[houses.size()][shopCount];
            for (int houseIndex = 0; houseIndex < houses.size(); houseIndex++) {
                int[] house = houses.get(houseIndex);
                for (int shopIndex = 0; shopIndex < shopCount; shopIndex++) {
                    int[] shop = shops.get(shopIndex);
                    distances[houseIndex][shopIndex] = Math.abs(house[0] - shop[0])
                            + Math.abs(house[1] - shop[1]);
                }
            }

            selectedShops = new int[keepCount];
            chooseShops(0, 0);
            System.out.println(bestDistance);
        }

        private static void chooseShops(int start, int selectedCount) {
            if (selectedCount == selectedShops.length) {
                int cityDistance = 0;
                for (int[] houseDistances : distances) {
                    int nearest = Integer.MAX_VALUE;
                    for (int shopIndex : selectedShops) {
                        nearest = Math.min(nearest, houseDistances[shopIndex]);
                    }
                    cityDistance += nearest;
                }
                bestDistance = Math.min(bestDistance, cityDistance);
                return;
            }

            int remaining = selectedShops.length - selectedCount;
            for (int shopIndex = start; shopIndex <= shopCount - remaining; shopIndex++) {
                selectedShops[selectedCount] = shopIndex;
                chooseShops(shopIndex + 1, selectedCount + 1);
            }
        }
    }
}
