import java.util.*;

public class Main {

    private static long findGap(List<int[]> rects, int low, int high, int axis) {
        int start = (axis == 0) ? 0 : 1;
        int end = (axis == 0) ? 2 : 3;

        TreeSet<Integer> coordSet = new TreeSet<>();
        coordSet.add(low);
        coordSet.add(high);

        for (int[] rect : rects) {
            coordSet.add(rect[start]);
            coordSet.add(rect[end]);
        }

        List<Integer> coords = new ArrayList<>(coordSet);
        List<Integer> freePoints = new ArrayList<>();

        for (int c : coords) {
            boolean covered = false;
            for (int[] rect : rects) {
                if (rect[start] < c && c < rect[end]) {
                    covered = true;
                    break;
                }
            }
            if (!covered) freePoints.add(c);
        }

        long minGap = Long.MAX_VALUE;
        for (int i = 0; i + 1 < freePoints.size(); i++) {
            int gap = freePoints.get(i + 1) - freePoints.get(i);
            if (gap == 1) return 1;
            if (gap < minGap) minGap = gap;
        }

        for (int i = 0; i + 1 < coords.size(); i++) {
            int a = coords.get(i);
            int b = coords.get(i + 1);
            if (b - a <= 1) continue;

            boolean insideAny = false;
            for (int[] rect : rects) {
                if (rect[start] <= a && b <= rect[end]) {
                    insideAny = true;
                    break;
                }
            }
            if (!insideAny) return 1;
        }

        return minGap == Long.MAX_VALUE ? 1 : minGap;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        List<int[]> rects = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int[] r = new int[4];
            for (int j = 0; j < 4; j++) r[j] = sc.nextInt();
            rects.add(r);
        }

        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        long width = findGap(rects, x1, x2, 0);
        long height = findGap(rects, y1, y2, 1);

        System.out.print(width * height); 
    }
}
