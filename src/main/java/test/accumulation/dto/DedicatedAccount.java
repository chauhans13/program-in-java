package test.accumulation.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DedicatedAccount {
    private String dedicatedAccountID;
    private String adjustmentAmountRelative;
    private String dedicatedAccountValueNew;
    private Object expiryDate;
    private Object startDate;
    private String dedicatedAccountUnitType;
    private String dedicatedAccountValue1;
    private String dedicatedAccountActiveValue1;
    private String productID;
    private String deleteCode;
}
