package problems;

import java.util.ArrayList;
import java.util.Random;

import static java.lang.System.exit;

public class TSP implements Problem<int[]>{

    private final Sample MAP;
    private final int size;
    private final ArrayList<int[]> foundList = new ArrayList<>();
    private long sizeFactorial;

    public TSP(int size) {

        this.size = size;
        switch (size) {
            case 5:
                this.MAP = Sample.SAMPLE_5;
                break;
            case 6:
                this.MAP = Sample.SAMPLE_6;
                break;
            case 17:
                this.MAP = Sample.SAMPLE_17;
                break;
            case 26:
                this.MAP = Sample.SAMPLE_26;
                break;
            default:
                //just to make Java happy:
                this.MAP = null;
                System.out.println("Wrong map size; Choose from: 5, 6, 17, or 26.");
                exit(1);
        }
        sizeFactorial = 1;
        for (int i = 1; i<= size; i++) {
            sizeFactorial *= i;
        }
    }

    public int[] generateNewState(int[] current) {
        Random rand = new Random();

        boolean notNewState;
        int index1 = rand.nextInt(size);
        int index2;
        int[] newState = new int[size];

        for(int i = 0; i < size; i++) {
            newState[i] = current[i];
        }

        do {
            index2 = rand.nextInt(size);
        } while (index2 == index1);

            do {
                int temp = newState[index1];
                newState[index1] = newState[index2];
                newState[index2] = temp;

                if (foundList.contains(newState)) {
                    notNewState = true;
                } else {
                    notNewState = false;
                }
            } while (notNewState);

            foundList.add(newState);

            return newState;
    }

    public double cost(int[] state){
        int totalCost = 0;

        if (foundList.size() == sizeFactorial) {
            totalCost = -1;
        }
        else {
            for (int i = 0; i < state.length - 1; i++) {
                totalCost += MAP.distanceMatrix()[state[i] - 1][state[i + 1] - 1];
            }
        }

        return totalCost;
    }

    public int[] getInitState() {
        Random rand = new Random();
        int[] state = new int[size];
        int randInt;
        boolean notPopulated = true;
        int i = 1;

        while (notPopulated) {
            randInt = rand.nextInt(size);
            if (state[randInt] == 0) {
                state[randInt] = i;
                i++;
            }
            if (i > size) {
                notPopulated = false;
            }
        }
        foundList.add(state);
        return state;
    }

    public double goalCost() { return -1;}

    public void printState(int[] state) {
        int totalCost = 0;

        for (int i = 0; i < size; i++) {
            System.out.print(state[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < state.length - 1; i++) {
            totalCost += MAP.distanceMatrix()[state[i] - 1][state[i + 1] - 1];
        }
        System.out.println("Cost: " + totalCost);
    }

}

