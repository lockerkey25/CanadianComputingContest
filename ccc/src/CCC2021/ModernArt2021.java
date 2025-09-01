package CCC2021;
public class ModernArt2021 {
    private int M;
    private int N;
    private int K;
    private String[] strokes;


    public ModernArt2021(int M, int N, int K, String... strokes) {
        this.M = M;
        this.N = N;
        this.K = K;
        this.strokes = strokes;
    }

    public int solveProblem() {
        boolean[][] ModernArt = new boolean[M][N];
        int totalWhite = 9;

        for (int i = 0; i < K; i++) {
            String[] arr = strokes[i].split(" ");
            String command = arr[0];
            int line = Integer.parseInt(arr[1]) - 1;

            if (command.equals("C")) {
                for (int j = 0; j < M; j++){
                    ModernArt[j][line] = !(ModernArt[j][line]);
                    if (ModernArt[j][line] == true)
                    totalWhite += 1;
                    else
                    totalWhite -= 1;
                }
            }
            else if (command.equals("R")){
                for (int j = 0; j < N; j++) {
                    ModernArt[line][j] = !(ModernArt[line][j]);
                    if (ModernArt[line][j] == true)
                    totalWhite += 1;
                    else
                    totalWhite -= 1;
                }

            }   
        }
        int totalBlack = M * N - totalWhite;
        return totalBlack;
    }
 


}