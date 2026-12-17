import java.io.*;
import java.util.*;

public class BFSShortestReach {

    static int[] findShortestReach(ArrayList<ArrayList<Integer>> graph, int start) {
        int n = graph.size() - 1; // Đỉnh đánh số từ 1 đến n, bỏ qua chỉ số 0
        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        dist[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : graph.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 6;
                    queue.offer(v);
                }
            }
        }

        // Lưu kết quả của (n - 1) đỉnh còn lại (bỏ qua đỉnh start)
        int[] costs = new int[n - 1];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (i == start) continue;
            costs[idx++] = dist[i];
        }

        return costs;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;

        int q = Integer.parseInt(firstLine.trim());
        StringBuilder out = new StringBuilder();

        while (q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                graph.get(u).add(v);
                graph.get(v).add(u);
            }

            int start = Integer.parseInt(br.readLine().trim());
            int[] costs = findShortestReach(graph, start);

            for (int i = 0; i < costs.length; i++) {
                if (i > 0) out.append(' ');
                out.append(costs[i]);
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}
