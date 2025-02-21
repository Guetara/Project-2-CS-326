package problems;

import java.util.Arrays;
import java.util.Random;
/*
public class TSP implements Problem<int[]>{

    private final int N;

    public TSP (int n) { N = n; }

    public int[] generateNewState(int[] current){
        Random rand = new Random();

        int index1 = rand.nextInt(N);
        int index2;

        do{
            index2 = rand.nextInt(N);
        } while(index2 == index1);

        int temp = current[index1];
        current[index1] = current[index2];
        current[index2] = temp;
        
        return current;
    }

    public double cost(int[] state){
        int conflicts = 0;
        for(int i=0; i<N-1; i++){
            for(int j=i+1; j<N; j++){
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

}

 */
