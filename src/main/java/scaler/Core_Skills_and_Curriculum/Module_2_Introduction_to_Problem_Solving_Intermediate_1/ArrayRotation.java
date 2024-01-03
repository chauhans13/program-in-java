package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayRotation {
    public static void main(String[] args) {
        //List<Integer> A = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        //int k=2;
        List<Integer> A = new ArrayList<>(Arrays.asList(7,4,2,10,5));
        int k=10;
        int rotationValue = k%A.size();
        ArrayRotation rotation = new ArrayRotation();
        rotation.arrayRotation((ArrayList<Integer>) A,0,A.size()-1);
        rotation.arrayRotation((ArrayList<Integer>) A,0,rotationValue-1);
        rotation.arrayRotation((ArrayList<Integer>) A,rotationValue,A.size()-1);
        System.out.println("Kth Rotation ="+A);
    }



    public ArrayList<Integer> arrayRotation(ArrayList<Integer> A, int L, int R) {

        while(L< R){
            int temp = A.get(L);
            A.set(L,A.get(R));
            A.set(R,temp);
            L++;
            R--;
        }
        return A;
    }
}
