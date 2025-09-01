package CCC2021;
public class ConcertForYou2021 {
    private int N;
    private String[] people;

    public ConcertForYou2021(int N, String... people) {
        this.N = N;
        this.people = people;
    }

    public int solveProblem() {
        // loop through all to find max
        int[] P = new int[N];
        int[] W = new int[N];
        int[] D = new int[N];
        int maxPosition = 0;
        int minPosition = 0;

        for (int i = 0; i < N; i++) {
            String[] arr = people[i].split(" ");

            P[i] = Integer.parseInt(arr[0]);
            W[i] = Integer.parseInt(arr[1]);
            D[i] = Integer.parseInt(arr[2]);

            int value = Integer.parseInt(arr[i]);
            if (value > maxPosition)
                maxPosition = value;

            if (value < minPosition)
                minPosition = value;
        }

        // loop through c = min to c = max
        for (int i = 0; i < N; i++) {
            String[] arr = people[i].split(" ");

            P[i] = Integer.parseInt(arr[0]);
            W[i] = Integer.parseInt(arr[1]);
            D[i] = Integer.parseInt(arr[2]);
            
            minPosition = Math.min(minPosition, P[i]);
            maxPosition = Math.max(maxPosition, P[i]);
        }

        int minTotalTime = 999999999;
        for (int c = minPosition; c <= maxPosition; c++) {
            int totalTime = 0;
            for (int j = 0; j < N; j++) {
                int distance = Math.abs(P[j] - c) - D[j];
                if (distance > 0) {
                    totalTime += distance * W[j];
                }
            }
            if (totalTime < minTotalTime) {
                minTotalTime = totalTime;
            }
        }
        return minTotalTime;
    }    
}
