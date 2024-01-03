package java8.realtime;


import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NthHighestSalary {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("Ankit",1000);
        map.put("Gaurav",1100);
        map.put("Sandeep",1200);
        map.put("Kapil",1300);
        map.put("Vinod",1400);
        map.put("Ravi",1500);
        map.put("Sonvir",1600);
        map.put("Rahul",1700);

        final Map.Entry<String, Integer> result = findNthHigestSalary(2, map);

        System.out.println("Nth Salary is="+result);

        Map<String, Integer> map1 = new HashMap<>();
        map1.put("Ankit",1000);
        map1.put("Gaurav",1000);
        map1.put("Sandeep",1200);
        map1.put("Kapil",1400);
        map1.put("Vinod",1400);
        map1.put("Ravi",1400);
        map1.put("Sonvir",1600);
        map1.put("Rahul",1600);

        final Map<Integer, List<Map.Entry<String, Integer>>> collect = map1.entrySet().stream().
                collect(Collectors.groupingBy(Map.Entry::getValue));

        System.out.println("Map with Value is="+collect);
        final Map<Integer, List<String>> filterMap = map1.entrySet().stream().
                collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.toList())));

        System.out.println("Map key is value and value is key is="+filterMap);

       /* final Map.Entry<Integer, List<String>> nthSalary = map1.entrySet().stream().
                collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.toList())))
                .entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
                .collect(Collectors.toList())
                .get(1);
*/
        System.out.println("Nth Salary is=="+findDyNthHigestSalary(2,map1));
    }

    public static  Map.Entry<String, Integer> findNthHigestSalary(int num, Map<String, Integer> map) {

        return map.entrySet().stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .collect(Collectors.toList()).get(num-1);
    }

    public static Map.Entry<Integer, List<String>> findDyNthHigestSalary(int num, Map<String, Integer> map) {

        return map.entrySet().stream().
                collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.toList())))
                .entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
                .collect(Collectors.toList())
                .get(num -1);
    }
}
