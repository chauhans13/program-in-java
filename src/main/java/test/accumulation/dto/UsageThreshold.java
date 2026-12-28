package test.accumulation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsageThreshold {

    private String usageThresholdID;
    private String usageThresholdValueNew;
    private String usageThresholdMonetaryValueNew;
}
