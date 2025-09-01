package CCC2022;

import CCCCommon.CCCSolved;

public class S2 extends CCCSolved {
    private String[] mustTogetherA;
    private String[] mustTogetherB;
    private String[] mustSeparateA;
    private String[] mustSeparateB;
    private String[] groupA;
    private String[] groupB;
    private String[] groupC;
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
            mustTogetherA = new String[lengthOfMustTogether];
            mustTogetherB = new String[lengthOfMustTogether];
            for (int i = 0; i < lengthOfMustTogether; i++) {
                String[] parts = fileBufferReader.readLine().trim().split(" ");
                mustTogetherA[i] = parts[0];
                mustTogetherB[i] = parts[1];
            }
            lengthOfMustSeparate = Integer.parseInt(fileBufferReader.readLine().trim());
            mustSeparateA = new String[lengthOfMustSeparate];
            mustSeparateB = new String[lengthOfMustSeparate];
            for (int i = 0; i < lengthOfMustSeparate; i++) {
                String[] parts = fileBufferReader.readLine().trim().split(" ");
                mustSeparateA[i] = parts[0];
                mustSeparateB[i] = parts[1];
            }
            lengthOfGroups = Integer.parseInt(fileBufferReader.readLine().trim());
            groupA = new String[lengthOfGroups];
            groupB = new String[lengthOfGroups];
            groupC = new String[lengthOfGroups];
            for (int i = 0; i < lengthOfGroups; i++) {
                String[] part = fileBufferReader.readLine().trim().split(" ");
                groupA[i] = part[0];
                groupB[i] = part[1];
                groupC[i] = part[2];
            }
        } catch (Exception e) {
            throw new RuntimeException("Error parsing S2 input", e);
        }
    }

    private boolean inSameGroup(String a, String b) {
        for (int i = 0; i < lengthOfGroups; i++) {
            boolean foundA = groupA[i].equals(a) || groupB[i].equals(a) || groupC[i].equals(a);
            boolean foundB = groupA[i].equals(b) || groupB[i].equals(b) || groupC[i].equals(b);
            if (foundA && foundB)
                return true;
        }
        return false;
    }

    @Override
    public int solveProblem() {
        int violations = 0;
        for (int i = 0; i < lengthOfMustTogether; i++) {
            if (!inSameGroup(mustTogetherA[i], mustTogetherB[i])) {
                violations++;
            }
        }
        for (int i = 0; i < lengthOfMustSeparate; i++) {
            if (inSameGroup(mustSeparateA[i], mustSeparateB[i])) {
                violations++;
            }
        }
        return violations;
    }
}
