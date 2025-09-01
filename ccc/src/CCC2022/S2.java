package CCC2022;

import java.util.HashMap;

import CCCCommon.CCCSolved;

public class S2 extends CCCSolved {
    private String[] mustTogether;
    private String[] mustSeparate;
    private HashMap<String,Integer> groupMap = new HashMap<>();
    public int lengthOfMustTogether;
    public int lengthOfMustSeparate;
    public int lengthOfGroups;

    public S2(String fileName) {
        super(fileName);
    }

    @Override
    public void parseData() {
        try {
            lengthOfMustTogether = Integer.parseInt(fileBufferReader.readLine().trim());
            mustTogether = new String[lengthOfMustTogether];
            for (int i = 0; i < lengthOfMustTogether; i++) {
                mustTogether[i]= fileBufferReader.readLine();
            }
            lengthOfMustSeparate = Integer.parseInt(fileBufferReader.readLine().trim());
            mustSeparate = new String[lengthOfMustSeparate];
            for (int i = 0; i < lengthOfMustSeparate; i++) {
                mustSeparate[i]= fileBufferReader.readLine();
            }
            lengthOfGroups = Integer.parseInt(fileBufferReader.readLine().trim());
            for (int i = 0; i < lengthOfGroups; i++) {
                String[] parts = fileBufferReader.readLine().split(" ");
                groupMap.put(parts[0], i);
                groupMap.put(parts[1], i);
                groupMap.put(parts[2], i);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error parsing S2 input", e);
        }
    }

    private boolean inSameGroup(String condition) {

        String[] parts = condition.split(" ");
        if(groupMap.get(parts[0]).equals(groupMap.get(parts[1]))){
            return true;
        }
        return false;
    }

    @Override
    public int solveProblem() {
        int violations = 0;
        for (int i = 0; i < lengthOfMustTogether; i++){
            if (!inSameGroup(mustTogether[i]))
                violations++;

        }
        for (int i = 0; i < lengthOfMustSeparate; i++){
            if (inSameGroup(mustSeparate[i])) {
                violations++;
            }
        }
        return violations;
    }
}
