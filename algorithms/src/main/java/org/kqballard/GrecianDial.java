package org.kqballard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GrecianDial {
    public static void main(String[] args) {
        System.out.println("Grecian Dial");
    }
    /*
     * Solve the Grecian dial puzzle
     *
     * TBD
     */
    public static void solvePuzzle() {

        int[] addends = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 26};
        findAllWithSum(42, addends);

        List<List<Integer>> rings = new ArrayList<>();
        List<Integer> ring1 = Arrays.asList(3, 4, 6, 7, 8, 10, 11, 13, 14, 15, 17, 21);
        List<Integer> ring2 = Arrays.asList(3, 4, 7, 8, 9, 11, 12, 14, 15, 18, 20, 21, 26);
        List<Integer> ring3 = Arrays.asList(2, 3, 4, 5, 6, 8, 9, 10, 12, 13, 14, 17, 19, 21, 22, 26);
        List<Integer> ring4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 16);
        rings.add(ring1);
        rings.add(ring2);
        rings.add(ring3);
        rings.add(ring4);

        Map<Integer, List<List<Integer>>> rays = solveGrecianDial();
//		System.out.println("Total possible combinations: " + rays.values().stream().map(list -> list.size()).mapToInt(size -> size).sum());
//
//		rays.entrySet().forEach(e -> {
//			System.out.println("Ring 4 value: " + e.getKey() + ", combinations: " + e.getValue().size());
//			System.out.println(e.getValue());
//		});
    }

    private static void findAllWithSum(int sum, int[] addends) {
        // TODO - implement this
        /*
         * Find all combinations of numbers in an array that sum to a given value
         *
         * Iterate the array and sum each set of two numbers
         * This is stored in a map of the sum and the two numbers that make it up
         */
//		for (int i = 0; i < addends.length; i++) {
//			for (int j = i + 1; j < addends.length; j++) {
//
//			}
//		}
//
//		return null;
        // create a sorted list to easily prune branches that exceed the target sum
        List<Integer> l = IntStream.of(addends).boxed().sorted(Integer::compareTo).collect(Collectors.toList());
        backtrack(l, sum, 0, new ArrayList<>(), 0);
    }

    private static void backtrack(List<Integer> numbers, int target, int currentSum, List<Integer> currentList, int startIndex) {
        // Base case: if current sum matches target, print the valid subset
        if (currentSum == target) {
            System.out.println("Combination found: " + currentList);
            return;
        }

        // Loop through the remaining candidates
        for (int i = startIndex; i < numbers.size(); i++) {
            int num = numbers.get(i);

            // Optimization: If adding the next smallest number exceeds target, break the loop
            if (currentSum + num > target) {
                break;
            }

            // Skip duplicate elements to avoid printing duplicate subsets
            if (i > startIndex && numbers.get(i).equals(numbers.get(i - 1))) {
                continue;
            }

            // Include the current element
            currentList.add(num);

            // Recursively search with the updated sum (i + 1 ensures each element is used once)
            backtrack(numbers, target, currentSum + num, currentList, i + 1);

            // Backtrack: Remove the element before the next iteration
            currentList.remove(currentList.size() - 1);
        }
    }

    /*
     * Find unique elements from each list that have sum of 42
     */
    private static Map<Integer, List<List<Integer>>> solveGrecianDial() {

        // Level 5 on level 4 on level 3 on level 2 on level 1
        // If top level > 0, subtract all below from top level
        // Done if all 12 columns total 42
        // Otherwise rotate columns by 1 and repeat

        // 5 levels, 1 (index 0) on bottom, 5 (index 4) on top
        // 12 columns/rays
        // 4 rings, 1 (index 3) outer-most, 4 (index 0) inner-most
        int[][][] columns = new int[5][12][4];

        // Level 5
        List<List<Integer>> level5 = Arrays.asList(
                Arrays.asList(0, 0, 0, 10),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 7),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 15),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 8),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 3),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 6),
                Arrays.asList(0, 0, 0, 0));

        columns[4][0] = new int[] {0, 0, 0, 10};
        columns[4][1] = new int[] {0, 0, 0, 0};
        columns[4][2] = new int[] {0, 0, 0, 7};
        columns[4][3] = new int[] {0, 0, 0, 0};
        columns[4][4] = new int[] {0, 0, 0, 15};
        columns[4][5] = new int[] {0, 0, 0, 0};
        columns[4][6] = new int[] {0, 0, 0, 8};
        columns[4][7] = new int[] {0, 0, 0, 0};
        columns[4][8] = new int[] {0, 0, 0, 3};
        columns[4][9] = new int[] {0, 0, 0, 0};
        columns[4][10] = new int[] {0, 0, 0, 6};
        columns[4][11] = new int[] {0, 0, 0, 0};

        // Level 4
        List<List<Integer>> level4 = Arrays.asList(
                Arrays.asList(0, 0, 14, 11),
                Arrays.asList(0, 0, 0, 6),
                Arrays.asList(0, 0, 9, 11),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 12, 6),
                Arrays.asList(0, 0, 0, 17),
                Arrays.asList(0, 0, 4, 7),
                Arrays.asList(0, 0, 0, 3),
                Arrays.asList(0, 0, 7, 0),
                Arrays.asList(0, 0, 15, 6),
                Arrays.asList(0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 11));

        columns[3][0] = new int[] {0, 0, 14, 11};
        columns[3][1] = new int[] {0, 0, 0, 6};
        columns[3][2] = new int[] {0, 0, 9, 11};
        columns[3][3] = new int[] {0, 0, 0, 0};
        columns[3][4] = new int[] {0, 0, 12, 6};
        columns[3][5] = new int[] {0, 0, 0, 17};
        columns[3][6] = new int[] {0, 0, 4, 7};
        columns[3][7] = new int[] {0, 0, 0, 3};
        columns[3][8] = new int[] {0, 0, 7, 0};
        columns[3][9] = new int[] {0, 0, 15, 6};
        columns[3][10] = new int[] {0, 0, 0, 0};
        columns[3][11] = new int[] {0, 0, 0, 11};

        // Level 3
        List<List<Integer>> level3 = Arrays.asList(
                Arrays.asList(0, 8, 9, 13),
                Arrays.asList(0, 0, 18, 21),
                Arrays.asList(0, 22, 11, 17),
                Arrays.asList(0, 0, 2, 4),
                Arrays.asList(0, 16, 14, 5),
                Arrays.asList(0, 0, 1, 0),
                Arrays.asList(0, 9, 12, 7),
                Arrays.asList(0, 0, 0, 8),
                Arrays.asList(0, 5, 21, 9),
                Arrays.asList(0, 0, 6, 13),
                Arrays.asList(0, 10, 15, 9),
                Arrays.asList(0, 0, 4, 7));

        columns[2][0] = new int[] {0, 8, 9, 13};
        columns[2][1] = new int[] {0, 0, 18, 21};
        columns[2][2] = new int[] {0, 22, 11, 17};
        columns[2][3] = new int[] {0, 0, 2, 4};
        columns[2][4] = new int[] {0, 16, 14, 5};
        columns[2][5] = new int[] {0, 0, 1, 0};
        columns[2][6] = new int[] {0, 7, 12, 7};
        columns[2][7] = new int[] {0, 0, 0, 8};
        columns[2][8] = new int[] {0, 5, 21, 9};
        columns[2][9] = new int[] {0, 0, 6, 13};
        columns[2][10] = new int[] {0, 10, 15, 9};
        columns[2][11] = new int[] {0, 0, 4, 7};

        // Level 2
        List<List<Integer>> level2 = Arrays.asList(
                Arrays.asList(12, 2, 6, 7),
                Arrays.asList(0, 13, 0, 14),
                Arrays.asList(6, 9, 14, 11),
                Arrays.asList(0, 0, 12, 0),
                Arrays.asList(10, 17, 3, 8),
                Arrays.asList(0, 19, 8, 0),
                Arrays.asList(10, 3, 9, 16),
                Arrays.asList(0, 12, 0, 2),
                Arrays.asList(1, 3, 9, 7),
                Arrays.asList(0, 26, 20, 0),
                Arrays.asList(9, 6, 12, 9),
                Arrays.asList(0, 0, 3, 0));

        columns[1][0] = new int[] {12, 2, 6, 7};
        columns[1][1] = new int[] {0, 13, 0, 14};
        columns[1][2] = new int[] {6, 9, 14, 11};
        columns[1][3] = new int[] {0, 0, 12, 0};
        columns[1][4] = new int[] {10, 17, 3, 8};
        columns[1][5] = new int[] {0, 19, 8, 0};
        columns[1][6] = new int[] {10, 3, 9, 16};
        columns[1][7] = new int[] {0, 12, 0, 2};
        columns[1][8] = new int[] {1, 3, 9, 7};
        columns[1][9] = new int[] {0, 26, 20, 0};
        columns[1][10] = new int[] {9, 6, 12, 9};
        columns[1][11] = new int[] {0, 0, 3, 0};

        // Level 1
        List<List<Integer>> level1 = Arrays.asList(
                Arrays.asList(7, 9, 14, 11),
                Arrays.asList(8, 9, 15, 14),
                Arrays.asList(8, 4, 4, 11),
                Arrays.asList(3, 4, 5, 11),
                Arrays.asList(4, 6, 6, 14),
                Arrays.asList(12, 6, 7, 11),
                Arrays.asList(2, 3, 8, 14),
                Arrays.asList(5, 3, 9, 11),
                Arrays.asList(10, 14, 10, 14),
                Arrays.asList(7, 14, 11, 14),
                Arrays.asList(16, 21, 12, 11),
                Arrays.asList(8, 21, 13, 14));

        columns[0][0] = new int[] {7, 9, 14, 11};
        columns[0][1] = new int[] {8, 9, 15, 14};
        columns[0][2] = new int[] {8, 4, 4, 11};
        columns[0][3] = new int[] {3, 4, 5, 11};
        columns[0][4] = new int[] {4, 6, 6, 14};
        columns[0][5] = new int[] {12, 6, 7, 11};
        columns[0][6] = new int[] {2, 3, 8, 14};
        columns[0][7] = new int[] {5, 3, 9, 11};
        columns[0][8] = new int[] {10, 14, 10, 14};
        columns[0][9] = new int[] {7, 14, 11, 14};
        columns[0][10] = new int[] {16, 21, 12, 11};
        columns[0][11] = new int[] {8, 21, 13, 14};

        boolean solved = false;
        List<Integer> levelsToRotate = new ArrayList<>();
        int[][][] rotatedColumns = columns.clone();
        int[] sums = new int[12];
        int[] levelCombinations = new int[] {4, 6, 4, 1};
        int levelCycle = 0;
        int levelCombination = levelCombinations[levelCycle];
        int column = 0;
        int cycle = 1;
        while (!solved) {

            sums[0] = sumOfColumn(rotatedColumns, 0);
            sums[1] = sumOfColumn(rotatedColumns, 1);
            sums[2] = sumOfColumn(rotatedColumns, 2);
            sums[3] = sumOfColumn(rotatedColumns, 3);
            sums[4] = sumOfColumn(rotatedColumns, 4);
            sums[5] = sumOfColumn(rotatedColumns, 5);
            sums[6] = sumOfColumn(rotatedColumns, 6);
            sums[7] = sumOfColumn(rotatedColumns, 7);
            sums[8] = sumOfColumn(rotatedColumns, 8);
            sums[9] = sumOfColumn(rotatedColumns, 9);
            sums[10] = sumOfColumn(rotatedColumns, 10);
            sums[11] = sumOfColumn(rotatedColumns, 11);

            System.out.print("Sums: ");
            for (int i = 0; i < 12; i++) {
                System.out.print(sums[i] + " ");
            }
            System.out.println();

            if (IntStream.of(sums).filter(z -> z == 42).count() == 12) {
                solved = true;
            }
            else {
                // Rotate...
                // First each level one at a time
                // Then each level with one other level
                // Then each level with two other levels
                // Then each level with three other levels
                rotatedColumns = rotate(rotatedColumns.clone(), getLevelsToRotate(cycle), column);
                column++;
            }

            // This happens before we've checked the sums from the previous cycle in order
            // to be ready to rotate if the results of the previous cycle don't succeed
            if (column == 12) {
                column = 0;
                rotatedColumns = columns.clone(); // Reset for next level
                if (levelCombination == 1) { // Just did last combo for this level so prepare for next level combos
                    // Rotate with next combination of levels
                    levelCombination = levelCombinations[levelCycle++];
                }
                else {
                    levelCombination--;
                }
                cycle++;
            }
        }

        return null;
    }

    private static List<Integer> getLevelsToRotate(int cycle) {
        switch (cycle) {
            case 1:
                return Arrays.asList(4);
            case 2:
                return Arrays.asList(3);
            case 3:
                return Arrays.asList(2);
            case 4:
                return Arrays.asList(1);
//		case 5:
//			return Arrays.asList(0);
            case 6:
                return Arrays.asList(4, 3);
            case 7:
                return Arrays.asList(4, 2);
            case 8:
                return Arrays.asList(4, 1);
//		case 9:
//			return Arrays.asList(4, 0);
            case 10:
                return Arrays.asList(3, 2);
            case 11:
                return Arrays.asList(3, 1);
//		case 12:
//			return Arrays.asList(3, 0);
            case 13:
                return Arrays.asList(2, 1);
//		case 14:
//			return Arrays.asList(2, 0);
//		case 15:
//			return Arrays.asList(1, 0);
            case 16:
                return Arrays.asList(4, 3, 2);
            case 17:
                return Arrays.asList(4, 3, 1);
//		case 18:
//			return Arrays.asList(4, 3, 0);
            case 19:
                return Arrays.asList(4, 2, 1);
//		case 20:
//			return Arrays.asList(4, 2, 0);
//		case 21:
//			return Arrays.asList(4, 1, 0);
            case 22:
                return Arrays.asList(3, 2, 1);
            case 23:
//			return Arrays.asList(3, 2, 0);
//		case 24:
//			return Arrays.asList(3, 1, 0);
            case 25:
                return Arrays.asList(4, 3, 2, 1);
            case 26:
//			return Arrays.asList(4, 3, 2, 0);
//		case 27:
//			return Arrays.asList(4, 3, 1, 0);
//		case 28:
//			return Arrays.asList(4, 2, 1, 0);
        }
        return new ArrayList<>();
    }

    private static int[][][] rotate(int[][][] columns, List<Integer> levelsToRotate, int column) {

        int[][] nextColumnForColumn = new int[12][11];
        nextColumnForColumn[0] = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        nextColumnForColumn[1] = new int[] {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0};
        nextColumnForColumn[2] = new int[] {3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 1};
        nextColumnForColumn[3] = new int[] {4, 5, 6, 7, 8, 9, 10, 11, 0, 1, 2};
        nextColumnForColumn[4] = new int[] {5, 6, 7, 8, 9, 10, 11, 0, 1, 2, 3};
        nextColumnForColumn[5] = new int[] {6, 7, 8, 9, 10, 11, 0, 1, 2, 3, 4};
        nextColumnForColumn[6] = new int[] {7, 8, 9, 10, 11, 0, 1, 2, 3, 4, 5};
        nextColumnForColumn[7] = new int[] {8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6};
        nextColumnForColumn[8] = new int[] {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7};
        nextColumnForColumn[9] = new int[] {10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8};
        nextColumnForColumn[10] = new int[] {11, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        nextColumnForColumn[11] = new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int[][] prevColumnForColumn = new int[12][12];
        prevColumnForColumn[0] = new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        prevColumnForColumn[1] = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        prevColumnForColumn[2] = new int[] {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0};
        prevColumnForColumn[3] = new int[] {3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 1};
        prevColumnForColumn[4] = new int[] {4, 5, 6, 7, 8, 9, 10, 11, 0, 1, 2};
        prevColumnForColumn[5] = new int[] {5, 6, 7, 8, 9, 10, 11, 0, 1, 2, 3};
        prevColumnForColumn[6] = new int[] {6, 7, 8, 9, 10, 11, 0, 1, 2, 3, 4};
        prevColumnForColumn[7] = new int[] {7, 8, 9, 10, 11, 0, 1, 2, 3, 4, 5};
        prevColumnForColumn[8] = new int[] {8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6};
        prevColumnForColumn[9] = new int[] {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7};
        prevColumnForColumn[10] = new int[] {10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8};
        prevColumnForColumn[11] = new int[] {11, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        switch (levelsToRotate.size()) {
            case 1:
                return rotate1(columns.clone(), levelsToRotate.get(0), column, nextColumnForColumn, prevColumnForColumn);
            case 2:
                return rotate2(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), column, nextColumnForColumn, prevColumnForColumn);
            case 3:
                return rotate3(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), levelsToRotate.get(2), column, nextColumnForColumn, prevColumnForColumn);
            case 4:
                return rotate4(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), levelsToRotate.get(2), levelsToRotate.get(3), column, nextColumnForColumn, prevColumnForColumn);
        }

        return null;
    }

    private static int[][][] rotate1(int[][][] columns, int level, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

        int[][][] rotated = new int[5][12][4];
        rotated = columns.clone();
        rotated[level] = columns[level].clone();

        int[] temp = columns[level][11 - column].clone();
        rotated[level][nextColumnForColumn[column][0]] = columns[level][prevColumnForColumn[column][0]].clone();
        rotated[level][nextColumnForColumn[column][1]] = columns[level][prevColumnForColumn[column][1]].clone();
        rotated[level][nextColumnForColumn[column][2]] = columns[level][prevColumnForColumn[column][2]].clone();
        rotated[level][nextColumnForColumn[column][3]] = columns[level][prevColumnForColumn[column][3]].clone();
        rotated[level][nextColumnForColumn[column][4]] = columns[level][prevColumnForColumn[column][4]].clone();
        rotated[level][nextColumnForColumn[column][5]] = columns[level][prevColumnForColumn[column][5]].clone();
        rotated[level][nextColumnForColumn[column][6]] = columns[level][prevColumnForColumn[column][6]].clone();
        rotated[level][nextColumnForColumn[column][7]] = columns[level][prevColumnForColumn[column][7]].clone();
        rotated[level][nextColumnForColumn[column][8]] = columns[level][prevColumnForColumn[column][8]].clone();
        rotated[level][nextColumnForColumn[column][9]] = columns[level][prevColumnForColumn[column][9]].clone();
        rotated[level][nextColumnForColumn[column][10]] = columns[level][prevColumnForColumn[column][10]].clone();
        rotated[level][column] = temp;

        return rotated;
    }

    private static int[][][] rotate2(int[][][] columns, Integer level1, Integer level2, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

        int[][][] rotated = new int[5][12][4];
        rotated = columns.clone();
        rotated[level1] = columns[level1].clone();
        rotated[level2] = columns[level2].clone();
        int[] temp1 = columns[level1][11 - column].clone();
        int[] temp2 = columns[level2][11 - column].clone();

        rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
        rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
        rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
        rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
        rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
        rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
        rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
        rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
        rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
        rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
        rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
        rotated[level1][column] = temp1;

        rotated[level2][nextColumnForColumn[column][0]] = columns[level2][prevColumnForColumn[column][0]].clone();
        rotated[level2][nextColumnForColumn[column][1]] = columns[level2][prevColumnForColumn[column][1]].clone();
        rotated[level2][nextColumnForColumn[column][2]] = columns[level2][prevColumnForColumn[column][2]].clone();
        rotated[level2][nextColumnForColumn[column][3]] = columns[level2][prevColumnForColumn[column][3]].clone();
        rotated[level2][nextColumnForColumn[column][4]] = columns[level2][prevColumnForColumn[column][4]].clone();
        rotated[level2][nextColumnForColumn[column][5]] = columns[level2][prevColumnForColumn[column][5]].clone();
        rotated[level2][nextColumnForColumn[column][6]] = columns[level2][prevColumnForColumn[column][6]].clone();
        rotated[level2][nextColumnForColumn[column][7]] = columns[level2][prevColumnForColumn[column][7]].clone();
        rotated[level2][nextColumnForColumn[column][8]] = columns[level2][prevColumnForColumn[column][8]].clone();
        rotated[level2][nextColumnForColumn[column][9]] = columns[level2][prevColumnForColumn[column][9]].clone();
        rotated[level2][nextColumnForColumn[column][10]] = columns[level2][prevColumnForColumn[column][10]].clone();
        rotated[level2][column] = temp2;

        return rotated;
    }

    private static int[][][] rotate3(int[][][] columns, Integer level1, Integer level2, Integer level3,
                                     int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

        int[][][] rotated = new int[5][12][4];
        int[] temp = columns[level1][11 - column].clone();
        rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
        rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
        rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
        rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
        rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
        rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
        rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
        rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
        rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
        rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
        rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
        rotated[level1][column] = temp;

        return rotated;
    }

    private static int[][][] rotate4(int[][][] columns, Integer level1, Integer level2, Integer level3,
                                     Integer level4, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

        int[][][] rotated = new int[5][12][4];
        int[] temp = columns[level1][11 - column].clone();
        rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
        rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
        rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
        rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
        rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
        rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
        rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
        rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
        rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
        rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
        rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
        rotated[level1][column] = temp;

        return rotated;
    }

    private static int sumOfColumn(int[][][] columns, int i) {

//		int ring1Level5 = columns[4][i][0];
//		int ring2Level5 = columns[4][i][1];
//		int ring3Level5 = columns[4][i][2];
        int ring4Level5 = columns[4][i][3];

//		int ring1Level4 = columns[3][i][0];
//		int ring2Level4 = columns[3][i][1];
        int ring3Level4 = columns[3][i][2];
        int ring4Level4 = columns[3][i][3];

//		int ring1Level3 = columns[2][i][0];
        int ring2Level3 = columns[2][i][1];
        int ring3Level3 = columns[2][i][2];
        int ring4Level3 = columns[2][i][3];

        int ring1Level2 = columns[1][i][0];
        int ring2Level2 = columns[1][i][1];
        int ring3Level2 = columns[1][i][2];
        int ring4Level2 = columns[1][i][3];

        int ring1Level1 = columns[0][i][0];
        int ring2Level1 = columns[0][i][1];
        int ring3Level1 = columns[0][i][2];
        int ring4Level1 = columns[0][i][3];

        int ring1Sum;
        int ring2Sum;
        int ring3Sum;
        int ring4Sum;

        if (ring1Level2 > 0) {
            ring1Sum = ring1Level2 - ring1Level1;
        }
        else {
            ring1Sum = ring1Level1;
        }

        if (ring2Level3 > 0) {
            ring2Sum = ring2Level3 - ring2Level2 - ring2Level1;
        }
        else {
            if (ring2Level2 > 0) {
                ring2Sum = ring2Level2 - ring2Level1;
            }
            else {
                ring2Sum = ring2Level1;
            }
        }

        if (ring3Level4 > 0) {
            ring3Sum = ring3Level4 - ring3Level3 - ring3Level2 - ring3Level1;
        }
        else {
            if (ring3Level3 > 0) {
                ring3Sum = ring3Level3 - ring3Level2 - ring3Level1;
            }
            else {
                if (ring3Level2 > 0) {
                    ring3Sum = ring3Level2 - ring3Level1;
                }
                else {
                    ring3Sum = ring3Level1;
                }
            }
        }

        if (ring4Level5 > 0) {
            ring4Sum = ring4Level5 - ring4Level4 - ring4Level3 - ring4Level2 - ring4Level1;
        }
        else {
            if (ring4Level4 > 0) {
                ring4Sum = ring4Level4 - ring4Level3 - ring4Level2 - ring4Level1;
            }
            else {
                if (ring4Level3 > 0) {
                    ring4Sum = ring4Level3 - ring4Level2 - ring4Level1;
                }
                else {
                    if (ring4Level2 > 0) {
                        ring4Sum = ring4Level2 - ring4Level1;
                    }
                    else {
                        ring4Sum = ring4Level1;
                    }
                }
            }
        }

        return ring1Sum + ring2Sum + ring3Sum + ring4Sum;
    }


//	List<List<Integer>> rings = new ArrayList<>();
//	List<Integer> ring1 = Arrays.asList(3, 4, 6, 7, 8, 10, 11, 13, 14, 15, 17, 21);
//	List<Integer> ring2 = Arrays.asList(1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 18, 20, 21, 26);
//	List<Integer> ring3 = Arrays.asList(2, 3, 4, 5, 6, 8, 9, 10, 12, 13, 14, 17, 19, 21, 22, 26);
//	List<Integer> ring4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 16);
//
//	List<Integer> ring3ValidWith1InRing4 = Arrays.asList(3, 5, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith2InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith3InRing4 = Arrays.asList(4, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith4InRing4 = Arrays.asList(5, 6, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith5InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith6InRing4 = Arrays.asList(5, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith7InRing4 = Arrays.asList(5, 8, 9, 10, 12, 13, 14, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith8InRing4 = Arrays.asList(4, 5, 9, 10, 12, 13, 16, 19, 21, 22, 26);
//	List<Integer> ring3ValidWith9InRing4 = Arrays.asList(5, 6, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith10InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 14, 16, 17, 19, 22, 26);
//	List<Integer> ring3ValidWith12InRing4 = Arrays.asList(2, 5, 6, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith16InRing4 = Arrays.asList(5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//
//	List<Integer> ring2ValidWith2InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith3InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith4InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith5InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15, 21);
//	List<Integer> ring2ValidWith6InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith8InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15);
//	List<Integer> ring2ValidWith9InRing3 = Arrays.asList(1, 3, 4, 6, 12, 14, 18, 26);
//	List<Integer> ring2ValidWith10InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15);
//	List<Integer> ring2ValidWith12InRing3 = Arrays.asList(1, 4, 5, 6, 7, 8, 9, 10, 11, 12 ,13, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith13InRing3 = Arrays.asList(1, 4, 5, 6, 7, 8, 9, 10, 11, 12 ,13, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith14InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith17InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith19InRing3 = Arrays.asList(1, 4, 6, 7, 8, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith21InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith22InRing3 = Arrays.asList(4, 7, 9, 11, 12, 14, 15);
//	List<Integer> ring2ValidWith26InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 20, 26);
//
//	List<Integer> ring1ValidWith3InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 14, 15, 17);
//	List<Integer> ring1ValidWith4InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith7InRing2 = Arrays.asList(4, 5, 7, 8, 9, 11, 13, 14, 17, 21);
//	List<Integer> ring1ValidWith8InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith9InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 13, 15, 17);
//	List<Integer> ring1ValidWith10InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith11InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith12InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith13InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith14InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith15InRing2 = Arrays.asList(3, 6, 7, 8, 9, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith18InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17, 21, 26);
//	List<Integer> ring1ValidWith20InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith21InRing2 = Arrays.asList(3, 6, 7, 8, 9, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith26InRing2 = Arrays.asList(3, 4, 6, 7, 8, 9, 10, 11, 15, 17);
//
//	rings.add(ring1);
//	rings.add(ring2);
//	rings.add(ring3);
//	rings.add(ring4);
//
//	List<List<Integer>> rays = new ArrayList<>();
//	// Find all combinations of a single element from each ring with sum of 42.
//
//	for (Integer i : rings.get(0)) {
//		for (Integer j : rings.get(1)) {
//			for (Integer k : rings.get(2)) {
//				for (Integer l : rings.get(3)) {
//					if (i + j + k + l == 42) {
//						List<Integer> list = Arrays.asList(l, k, j, i);
//						if (!rays.contains(list)) {
//						rays.add(list);
//						}
//					}
//				}
//			}
//		}
//	}
//	rays = rays.stream().filter(l -> {
//		if (
//				// Ring 3 (index 1) not possible with ring 4 (index = 0)
//				(l.get(0) == 1 && !ring3ValidWith1InRing4.contains(l.get(1))) ||
//				(l.get(0) == 2 && !ring3ValidWith2InRing4.contains(l.get(1))) ||
//				(l.get(0) == 3 && !ring3ValidWith3InRing4.contains(l.get(1))) ||
//				(l.get(0) == 4 && !ring3ValidWith4InRing4.contains(l.get(1))) ||
//				(l.get(0) == 5 && !ring3ValidWith5InRing4.contains(l.get(1))) ||
//				(l.get(0) == 6 && !ring3ValidWith6InRing4.contains(l.get(1))) ||
//				(l.get(0) == 7 && !ring3ValidWith7InRing4.contains(l.get(1))) ||
//				(l.get(0) == 8 && !ring3ValidWith8InRing4.contains(l.get(1))) ||
//				(l.get(0) == 9 && !ring3ValidWith9InRing4.contains(l.get(1))) ||
//				(l.get(0) == 10 && !ring3ValidWith10InRing4.contains(l.get(1))) ||
//				(l.get(0) == 12 && !ring3ValidWith12InRing4.contains(l.get(1))) ||
//				(l.get(0) == 16 && !ring3ValidWith16InRing4.contains(l.get(1))) ||
//				// Ring 2 (index 2) not possible with ring 3 (index 1)
//				(l.get(1) == 2 && !ring2ValidWith2InRing3.contains(l.get(2))) ||
//				(l.get(1) == 3 && !ring2ValidWith3InRing3.contains(l.get(2))) ||
//				(l.get(1) == 4 && !ring2ValidWith4InRing3.contains(l.get(2))) ||
//				(l.get(1) == 5 && !ring2ValidWith5InRing3.contains(l.get(2))) ||
//				(l.get(1) == 6 && !ring2ValidWith6InRing3.contains(l.get(2))) ||
//				(l.get(1) == 8 && !ring2ValidWith8InRing3.contains(l.get(2))) ||
//				(l.get(1) == 9 && !ring2ValidWith9InRing3.contains(l.get(2))) ||
//				(l.get(1) == 10 && !ring2ValidWith10InRing3.contains(l.get(2))) ||
//				(l.get(1) == 12 && !ring2ValidWith12InRing3.contains(l.get(2))) ||
//				(l.get(1) == 13 && !ring2ValidWith13InRing3.contains(l.get(2))) ||
//				(l.get(1) == 14 && !ring2ValidWith14InRing3.contains(l.get(2))) ||
//				(l.get(1) == 17 && !ring2ValidWith17InRing3.contains(l.get(2))) ||
//				(l.get(1) == 19 && !ring2ValidWith19InRing3.contains(l.get(2))) ||
//				(l.get(1) == 21 && !ring2ValidWith21InRing3.contains(l.get(2))) ||
//				(l.get(1) == 22 && !ring2ValidWith22InRing3.contains(l.get(2))) ||
//				(l.get(1) == 26 && !ring2ValidWith26InRing3.contains(l.get(2))) ||
//				// Ring 1 (index 3) not possible with ring 2 (index 2)
//				(l.get(2) == 3 && !ring1ValidWith3InRing2.contains(l.get(3))) ||
//				(l.get(2) == 4 && !ring1ValidWith4InRing2.contains(l.get(3))) ||
//				(l.get(2) == 7 && !ring1ValidWith7InRing2.contains(l.get(3)))||
//				(l.get(2) == 8 && !ring1ValidWith8InRing2.contains(l.get(3))) ||
//				(l.get(2) == 9 && !ring1ValidWith9InRing2.contains(l.get(3))) ||
//				(l.get(2) == 10 && !ring1ValidWith10InRing2.contains(l.get(3))) ||
//				(l.get(2) == 11 && !ring1ValidWith11InRing2.contains(l.get(3))) ||
//				(l.get(2) == 12 && !ring1ValidWith12InRing2.contains(l.get(3))) ||
//				(l.get(2) == 13 && !ring1ValidWith13InRing2.contains(l.get(3))) ||
//				(l.get(2) == 14 && !ring1ValidWith14InRing2.contains(l.get(3))) ||
//				(l.get(2) == 15 && !ring1ValidWith15InRing2.contains(l.get(3))) ||
//				(l.get(2) == 18 && !ring1ValidWith18InRing2.contains(l.get(3))) ||
//				(l.get(2) == 20 && !ring1ValidWith20InRing2.contains(l.get(3))) ||
//				(l.get(2) == 21 && !ring1ValidWith21InRing2.contains(l.get(3))) ||
//				(l.get(2) == 26 && !ring1ValidWith26InRing2.contains(l.get(3)))
//
//			)
//			return false;
//
//		return true;
//	}).collect(Collectors.toList());
//
//	Map<Integer, List<List<Integer>>> rayMap = new TreeMap<>();
//	for (List<Integer> ringCombo : rays) {
//		List<List<Integer>> raysForRing4Value = rayMap.get(ringCombo.get(0));
//		if (raysForRing4Value == null) {
//			raysForRing4Value = new ArrayList<>();
//		}
//		raysForRing4Value.add(ringCombo);
//		rayMap.put(ringCombo.get(0), raysForRing4Value);
//	}
//
//	return rayMap;

}
