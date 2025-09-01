package CCC2021;
public class Fence2021 {
    private String numberOfFence;
    private String fenceHeight;
    private String fenceBase;

    public Fence2021(String numberOfFence, String fenceHeight, String fenceBase) {
        this.numberOfFence = numberOfFence;
        this.fenceHeight = fenceHeight;
        this.fenceBase = fenceBase;
    }
    
    public float solveProblem() {
        int numberOfFenceInt = Integer.parseInt(numberOfFence);
        String[] fenceHeightArray =  fenceHeight.split(" ");
        String[] fenceBaseArray = fenceBase.split(" ");

        float finalArea = 0;

        for (int i = 0; i < numberOfFenceInt; i++) {
            float leftHeight = Integer.parseInt(fenceHeightArray[i]);
            float rightHeight = Integer.parseInt(fenceHeightArray[i + 1]);

            int width = Integer.parseInt(fenceBaseArray[i]);

            float tempArea = width * (leftHeight + rightHeight)/2;
            finalArea += tempArea;
        }

        return finalArea;
    }
}