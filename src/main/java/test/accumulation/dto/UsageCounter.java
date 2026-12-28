package test.accumulation.dto;

import lombok.*;

import java.util.List;

@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsageCounter {

    private String usageCounterID;
    private String usageCounterValueNew;
    List<UsageThreshold> usageThresHolds;
    private String usageCounterMonetaryValueNew;
    private String status;
}
