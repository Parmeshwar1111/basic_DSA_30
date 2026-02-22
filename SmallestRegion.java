import java.util.*;

public class SmallestRegion {

    static long compute(List<int[]> rects, int low, int high, int axis) {
        int idxL = (axis == 0 ? 0 : 1);
        int idxH = (axis == 0 ? 2 : 3);

        TreeSet<Integer> setCoords = new TreeSet<>();
        setCoords.add(low);
        setCoords.add(high);
        for (int[] r : rects) {
            setCoords.add(r[idxL]);
            setCoords.add(r[idxH]);
        }

        List<Integer> coords = new ArrayList<>(setCoords);
        List<Integer> valid = new ArrayList<>();

        for (int x : coords) {
            boolean inside = false;
            for (int[] r : rects) {
                if (r[idxL] < x && x < r[idxH]) { 
                    inside = true;
                    break;
                }
            }
            if (!inside) valid.add(x);
        }

        long INF = Long.MAX_VALUE / 4; 
        long best = INF;

       
        for (int i = 0; i + 1 < valid.size(); ++i) {
            int d = valid.get(i + 1) - valid.get(i);
            if (d == 1) return 1; 
            if (d < best) best = d;
        }

       
        for (int i = 0; i + 1 < coords.size(); ++i) {
            int x = coords.get(i);
            int y = coords.get(i + 1);
            if (y - x <= 1) continue;
            boolean fullyCovered = false;
            for (int[] r : rects) {
                if (r[idxL] <= x && y <= r[idxH]) {
                    fullyCovered = true;
                    break;
                }
             }
            if (!fullyCovered) return 1;}

     
        if (best == INF) return 0L;
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        List<int[]> rects = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            int[] r = new int[4];
            for (int j = 0; j < 4; ++j) r[j] = sc.nextInt();
            rects.add(r);
        }

        int ox1 = sc.nextInt();
        int oy1 = sc.nextInt();
        int ox2 = sc.nextInt();
        int oy2 = sc.nextInt();

        long w = compute(rects, ox1, ox2, 0);
        long h = compute(rects, oy1, oy2, 1);

        long area = w * h;
        System.out.println("output => "+area);
    }
}
