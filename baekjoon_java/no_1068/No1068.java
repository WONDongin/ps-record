package no_1068;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
/*
문제: 트리

로직
- 부모 배열로 각 노드의 자식 목록을 만든다.
- 루트에서 DFS를 실행해 남은 리프 노드의 개수를 구한다.

핵심 구현
- 삭제할 노드를 부모의 자식 목록에서 제외해 해당 서브트리로 가는 경로를 끊는다.
- DFS에서 자식 목록이 비어 있으면 리프 노드 한 개를 반환한다.

포인트
- 루트를 삭제하면 남는 노드가 없으므로 0을 출력한다.
- 유일한 자식이 삭제된 부모도 리프 노드로 센다.

회고
- 삭제할 노드로 이어지는 간선 하나를 제외해 자손을 개별적으로 지우는 작업을 줄였다.
*/
public class No1068 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int nodeCount = Integer.parseInt(reader.readLine());
            StringTokenizer parents = new StringTokenizer(reader.readLine());
            int removed = Integer.parseInt(reader.readLine());

            List<List<Integer>> children = new ArrayList<>(nodeCount);
            for (int node = 0; node < nodeCount; node++) {
                children.add(new ArrayList<>());
            }

            int root = -1;
            for (int node = 0; node < nodeCount; node++) {
                int parent = Integer.parseInt(parents.nextToken());
                if (parent == -1) {
                    root = node;
                } else if (node != removed) {
                    children.get(parent).add(node);
                }
            }

            System.out.println(root == removed ? 0 : countLeaves(root, children));
        }

        private static int countLeaves(int node, List<List<Integer>> children) {
            List<Integer> childNodes = children.get(node);
            if (childNodes.isEmpty()) {
                return 1;
            }

            int leafCount = 0;
            for (int child : childNodes) {
                leafCount += countLeaves(child, children);
            }
            return leafCount;
        }
    }
}
