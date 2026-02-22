import java.io.*;
import java.util.*;
  
class F1Logistics {

    static class Event {
        int x, y, d;
        Event(int a, int b, int c) {
            x = a; y = b; d = c;
        }
    }

    private static boolean reachable(Event e1, Event e2) {
        if (e2.d <= e1.d) return false;
        int time = Math.abs(e1.x - e2.x) + Math.abs(e1.y - e2.y);
        return (e2.d - e1.d) >= time;
    }

    private static boolean tryMatch(int u, List<List<Integer>> adj, boolean[] vis, int[] link) {
        for (int v : adj.get(u)) {
            if (vis[v]) continue;
            vis[v] = true;
            if (link[v] == -1 || tryMatch(link[v], adj, vis, link)) {
                link[v] = u;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(in.readLine().trim());
        Event[] e = new Event[n];

        for (int i = 0; i < n; i++) {
            String[] t = in.readLine().split("\\s+");
            e[i] = new Event(Integer.parseInt(t[0]), Integer.parseInt(t[1]), Integer.parseInt(t[2]));
        }

        Arrays.sort(e, Comparator.comparingInt(a -> a.d));

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (reachable(e[i], e[j])) adj.get(i).add(j);
            }
        }

        int[] link = new int[n];
        Arrays.fill(link, -1);
        int matches = 0;

        for (int i = 0; i < n; i++) {
            boolean[] vis = new boolean[n];
            if (tryMatch(i, adj, vis, link)) matches++;
        }

        System.out.print(n - matches);
    }
}
