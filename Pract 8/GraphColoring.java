import java.util.Arrays;

class GraphColoring {
    int m;      
    int[] x;
    boolean found = true;

    GraphColoring(int m, int[] p) {
        this.m = m;
        x = p;
    }
    void mcolor(int k, int[][] G) {
        if (k == G.length) {
            System.out.println(Arrays.toString(x));
            return;
        }
        while (found) {
            Nextvalue(k, G);
            if (x[k] == 0) return;
            mcolor(k + 1, G);
        }
    }

    void Nextvalue(int k, int[][] G) {
        int n = G.length;
        while (true) {
            x[k]=(x[k]+1)%(m+1);
            if (x[k] == 0) return;
            boolean valid = true;
            for (int j = 0; j < n; j++) {
                if (G[k][j] != 0 && x[k] == x[j]) {
                    valid = false;
                    break;
               }
            }
            if (valid) return;
        }
    }
    public static void main(String[] args) {
        int[][] G = {
            {0, 1, 0, 1},
            {1, 0, 1, 0},
            {0, 1, 0, 1},
            {1, 0, 1, 0}
        };
        int m = 3;
        int[] x = new int[G.length];
        GraphColoring gc = new GraphColoring(m, x);
        gc.mcolor(0, G);

    }
}