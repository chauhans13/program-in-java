package test;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class RefillIdFinder {

    public static String findRefillId(String val, String amount) {
        final String[] split = val.split(";");
        Map<String, String> refillIdMap = Arrays.stream(split)
                .map(s -> s.split(":"))
                .collect(Collectors.toMap(arr -> arr[0], arr -> arr[1]));

        Optional<String> matchingRefillId = refillIdMap.entrySet().stream()
                .filter(entry -> isAmountInRange(amount, entry.getValue()))
                .map(Map.Entry::getKey)
                .findFirst();

        return matchingRefillId.orElse(null);
    }

    private static boolean isAmountInRange(String amount, String range) {
        String[] limits = range.split("-");
        int lowerLimit = Integer.parseInt(limits[0]);
        int upperLimit = limits.length > 1 ? Integer.parseInt(limits[1]) : lowerLimit; // Use lowerLimit if upper limit is not specified
        int inputAmount = Integer.parseInt(amount);
        return inputAmount >= lowerLimit && inputAmount <= upperLimit;
    }

    public static void main(String[] args) {
        /*String val = "5A:5000:32536141790401;5B:10000-29999:32536141790401";
        String amount1 = "5000";
        String amount2 = "15000";

        String refillId1 = findRefillId(val, amount1);
        String refillId2 = findRefillId(val, amount2);

        System.out.println("Refill ID for amount " + amount1 + ": " + refillId1); // Output: 5A
        System.out.println("Refill ID for amount " + amount2 + ": " + refillId2); // Output: 5B*/
        /*String val = "5A:5000:32536141790401";
        String amount1 = "5000";
        System.out.println("Refill ID for amount " + amount1 + ": " + findRefillId(val, amount1));*/

        //String val = "5A:5000-9999;5B:10000-29999";
        String val = "PA:2000-4000:3:0000;PB:5000-9000:7:0000;PC:10000-14000:15:0000;PD:15000-19000:20:0000;PE:20000-49000:30:0000;PF:50000-59000:45:0000;PG:60000-99000:60:0000;PH:100000-149000:75:0000;PI:150000-249000:90:0000;PJ:250000-1000000:120:0000;";
        String amount1 = "6000";
        String amount2 = "15000";

        String refillId1 = findRefillId(val, amount1);
        //String refillId2 = findRefillId(val, amount2);

        System.out.println("Refill ID for amount " + amount1 + ": " + refillId1); // Output: 5A
       // System.out.println("Refill ID for amount " + amount2 + ": " + refillId2); // Output: 5B

    }
}
