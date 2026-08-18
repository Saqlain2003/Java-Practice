package PrefixSumProblem;

public class LeetCode1854 {
    public static int maximumPopulation(int[][] logs) {

        int[] yearChanges = new int[101];
        int startYear = 1950;

        for(int[] log : logs) {
            int birthYear = log[0];
            int deathYear = log[1];

            yearChanges[birthYear - startYear] +=1;

            if(deathYear <= 2050) {
                yearChanges[deathYear - startYear] -=1;
            }
        }

        int maxPopulation = -1;
        int currentPopulation = 0;
        int earliestMaxYear = startYear;

        for(int i =0; i < yearChanges.length; i++) {
            currentPopulation += yearChanges[i];

            if(currentPopulation > maxPopulation) {
                maxPopulation = currentPopulation;

                earliestMaxYear = i + startYear;
            }
        }

        return earliestMaxYear;
    }

    public static void main(String[] args) {
        int[][] logs = {{1993,1999},{2000,2010}};
        int result = maximumPopulation(logs);
        System.out.println(result);
    }
}
