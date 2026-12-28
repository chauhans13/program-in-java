package test.accumulation.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PpsrProductRolloverRulesetMappingDto {

    private static final long serialVersionUID = -8767573647812014987L;

    private Long id;

    private String productId;

    private String rollover_po;

    private String rulesetName;

    private String scenario;

    private String attributeName;

}
