package test.accumulation.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
public class PpsrProductCsElementDto implements Serializable {

    private static final long serialVersionUID = -8783799264817895123L;

    private String id;

    private String type;

    private String unit;

    private boolean templateOffer;

    private String value;

    private Integer expiryDays;
    
    private Integer dormantValidityPeriod;

    private Object startDate;

    private Object expiryDate;

    private String dedicatedAccountActiveValue1;

    private String unitType;

    private String productId;

    private String offerState;

    private PpsrProductCsElementDto ppsrProductCsElementDto;

    private List<OfferUpdateAtribute> attributeList;

    private List<OfferTreeAtrribute> treeMapList;

    private List<PpsrProductCsElementDto> dedicatedAccounts;

    private List<PpsrProductCsElementDto> usageCounterThresholds;

    private List<PpsrProductCsElementDto> usageThresholds;

    private String cfssSpecificationSubType;
    
    private String tpsAttributes;

    private Boolean isDa;
    
    private String quotaName;

}