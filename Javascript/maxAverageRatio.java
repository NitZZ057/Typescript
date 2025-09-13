class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        ArrayList<Double> ratio = new ArrayList<>();
        double tRatio = 0;
        for (int i = 0; i < classes.length; i++) {
            double r = classes[i][0] / classes[i][1];
            tRatio += r;
            ratio.add(r);
        }
        double maxRatio = 0;
        for (int j = 0; j < classes.length; j++) {
            tRatio = tRatio - ratio.get(j);
            double newR = (classes[j][0] + extraStudents) / (classes[j][1] + extraStudents);
            if ((tRatio + newR) / classes.length > maxRatio) {
                maxRatio = (tRatio + newR) / classes.length;
            }
            tRatio = tRatio + ratio.get(j);
        }
        return maxRatio;
    }
}