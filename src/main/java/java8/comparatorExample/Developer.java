package java8.comparatorExample;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Developer {
    private  String name;
    private BigDecimal salary;
    private Integer age;

}
