package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_16_Advance_DSA_4_mandatory_Context;
/*
given two integer arrays A and B of size N. ther are N gas stations along a circular route where the amount of gas at station i is A[i].
you have a car with an unlimited gas tank and it costs B[i] of gas to ravel from station i to its next station (i+1) you begin the journey with an empty tank at one of the gas stations.
return the minimum strting gas station index of you can travel around the circuit one otherwise return -1.
you can only travel in one direction i to i+1, i+2... n-1, 0,1,2.. completing the circuit means starting at i and ending up i again.
A = [1,2]
B = [2,1]
output =1
explantion 1:
if you start form index 0, you can fill in A[0]  =1 amount of gas now tank has 1 unit of gas but  you need B[0] = 2 gas to rael to station 1.
if you start form index 1  you can fill in A[1] = 2 amount of gas now your tank has 2 units of gas you need B[1] = 1 unit of additional gas making your current gas =1, it cost you B[0] = 2 to get statin 1, wchich you do and compete the circuit
 */
public class GasStation {
    public static int canCompleteCircuit(int[] A, int[] B) {
        int n = A.length;
        int totalGas = 0; // Total gas available
        int totalCost = 0; // Total gas required
        int currentGas = 0; // Current gas in the tank
        int startIndex = 0; // Starting index

        for (int i = 0; i < n; i++) {
            totalGas += A[i]; // Sum of all gas available
            totalCost += B[i]; // Sum of all gas required
            currentGas += A[i] - B[i]; // Current gas after traveling to the next station

            // If currentGas < 0, reset and try starting from the next station
            if (currentGas < 0) {
                startIndex = i + 1; // Update starting index
                currentGas = 0; // Reset current gas
            }
        }

        // If totalGas < totalCost, it's impossible to complete the circuit
        if (totalGas < totalCost) {
            return -1;
        }

        return startIndex;
    }

    public static void main(String[] args) {
        int[] A = {1, 2};
        int[] B = {2, 1};
        System.out.println(canCompleteCircuit(A, B)); // Output: 1
    }
}