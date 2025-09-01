package CCC2022;

import java.io.IOException;

import CCCCommon.CCCSolved;

public class S1 extends CCCSolved {
    private int N;
    public S1(String fileName) {
        super(fileName);
    }

    @Override
    public void parseData(){
        try {
            N = Integer.parseInt(this.fileBufferReader.readLine());
        } catch (NumberFormatException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public int solveProblem() {
        int fours = N / 4;
        int count = 0;
        for (int i = fours; i >= 0; i--) {
            int remaining = N - 4 * i;
            if (remaining % 5 == 0) {
                count++;
            }
        }
        return count;
    }
}
