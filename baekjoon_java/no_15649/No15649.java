package no_15649;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: N과 M (1)

로직
- 1부터 N까지의 자연수 중 중복 없이 M개의 숫자를 선택.
- DFS를 통해 가능한 모든 순열 탐색.
- M개의 숫자를 선택하면 현재 수열을 StringBuilder에 저장.

핵심 구현\
- arr 배열에 현재 선택한 숫자 저장.
- visited 배열을 통해 이미 선택한 숫자 확인.
- dfs(depth + 1)을 호출하여 다음 숫자 탐색.
- 재귀 호출이 끝나면 방문 상태를 false로 변경하여 복구.

포인트
- depth가 M에 도달하면 재귀 탐색 종료.
- 방문 상태를 복구하여 다른 경우의 수 탐색.
- 1부터 N까지 순서대로 탐색하여 사전 순 출력.

회고
- DFS와 백트래킹을 활용하여 순열을 구현.
- 재귀 호출 이후 방문 상태를 복구하는 과정의 중요성을 확인.
- 입력 처리 방식과 방문 배열 초기화에 주의할 필요가 있음.
*/
public class No15649 {
    static int N, M;
    static int[] arr;
    static boolean[] visited;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        // 선택한 숫자와 방문 여부를 저장할 배열 초기화
        arr = new int[M];
        visited = new boolean[N + 1];

        dfs(0);

        System.out.print(sb);
    }

    static void dfs(int depth) {
        // M개의 숫자를 선택하면 수열 출력
        if (depth == M) {
            for (int v : arr) {
                sb.append(v).append(' ');
            }
            sb.append('\n');
            return;
        }

        for (int i = 1; i <= N; i++) {
            // 이미 선택한 숫자는 건너뛰기
            if (visited[i]) continue;

            // 숫자 선택 및 방문 처리
            visited[i] = true;
            arr[depth] = i;

            // 다음 깊이 탐색
            dfs(depth + 1);

            // 이전 상태로 복구
            visited[i] = false;
        }
    }
}