package CCCCommon;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public abstract class CCCSolved{
	public String filePath;
	public BufferedReader fileBufferReader;
	public final String RESOURCE_FOLDER = "src/Resources/";

	// Abstract method to solve the problem
	public abstract int solveProblem();
    public abstract void parseData();

	public CCCSolved(String fileName){
		this.filePath = RESOURCE_FOLDER + fileName;
        try {
            this.fileBufferReader = new BufferedReader(new FileReader(filePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

	public void solveAndDisplay() {
	    long start = System.currentTimeMillis(); // Start timer before parsing
	    parseData();
	    int answer = solveProblem();
	    long after = System.currentTimeMillis();
	    long time = (after - start);
	    System.out.println("Time taken: " + time + "ms");
	    System.out.println(getClass().getPackage().getName() + " " + getClass().getSimpleName() + " Answer: " + answer);
	}
    public int solveProblem(BufferedReader reader) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'solveProblem'");
    }
}
