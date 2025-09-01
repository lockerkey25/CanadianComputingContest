package CCC2022;
public class S3 {
    private int[] piece;
    private int N, M, K;

    public S3(int N, int M, int K, int[] piece) {
        this.N = N;
        this.M = M;
        this.K = K;
        this.piece = piece;
    }

    private boolean isGood(int start, int end) {
        boolean[] seen = new boolean[M + 1];
        for (int i = start; i <= end; i++) {
            if (seen[piece[i]]) return false;
            seen[piece[i]] = true;
        }
        return true;
    }

    public long countGoodSamples() {
        long count = 0;
        for (int start = 0; start < N; start++) {
            for (int end = start; end < N; end++) {
                if (isGood(start, end)) count++;
            }
        }
        return count;
    }
}