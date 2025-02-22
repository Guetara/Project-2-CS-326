package problems;

import java.util.Arrays;
import java.util.Random;

import static java.lang.System.exit;

public class TSP implements Problem<int[]>{

    private final Sample MAP;
    private final int size;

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
    }

    public int[] generateNewState(int[] current){
        Random rand = new Random();

        int index1 = rand.nextInt(size);
        int index2;

        do{
            index2 = rand.nextInt(size);
        } while(index2 == index1);

        int temp = current[index1];
        current[index1] = current[index2];
        current[index2] = temp;
        
        return current;
    }

    public double cost(int[] state){
        int conflicts = 0;
        for(int i=0; i<size-1; i++){
            for(int j=i+1; j<size; j++){
                //checking all the row conflicts
                if(state[i] == state[j]){
                    conflicts++;
                }
                //check all the diagonal conflicts
                if(Math.abs(state[i]-state[j]) == Math.abs(i-j)){
                    conflicts++;
                }
            }
        }
        return conflicts;
    }

    public int[] getInitState() {
        Random rand = new Random();
        int[] state = new int[size];
        for(int i = 0; i < size; i++) {
            state[i] =  rand.nextInt(size);
        }
        return state;
    }

    public double goalCost() { return -1;}

    public void printState(int[] state) {
        for (int i = 0; i < size; i++) {
            System.out.print(state[i] + " ");
        }
        System.out.println();
        System.out.println("Cost: " + cost(state));
    }

}

