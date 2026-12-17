import java.io.*;
import java.util.*;

public class ShortestPath {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int vertex;
        long dist; // Dùng long để tránh tràn số khi cộng trọng số

        Node(int vertex, long dist) {
            this.vertex = vertex;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            return Long.compare(this.dist, other.dist);
        }
    }

    static List<Long> shortestReach(int n, List<List<Edge>> adj, int start) {
        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n + 1];
        boolean[] visited = new boolean[n + 1];
        Arrays.fill(dist, INF);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[start] = 0;
        pq.offer(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            long d = current.dist;

            // Đã chọn/xử lý đỉnh u trước đó thì bỏ qua
            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            // Duyệt các đỉnh kề và đẩy đường đi mới vào hàng ưu tiên
            for (Edge e : adj.get(u)) {
                int v = e.to;
                if (!visited[v] && d + e.weight < dist[v]) {
                    dist[v] = d + e.weight;
                    pq.offer(new Node(v, dist[v]));
                }
            }
        }

        List<Long> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i == start) continue;
            result.add(dist[i] == INF ? -1L : dist[i]);
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String firstLine = br.readLine();
        if (firstLine == null) return;
        int t = Integer.parseInt(firstLine.trim());

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            List<List<Edge>> adj = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());

                // Đồ thị vô hướng (nếu đề bài của bạn là đồ thị có hướng thì bỏ dòng v -> u)
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            int start = Integer.parseInt(br.readLine().trim());
            List<Long> ans = shortestReach(n, adj, start);

            for (int i = 0; i < ans.size(); i++) {
                if (i > 0) out.append(' ');
                out.append(ans.get(i));
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}