package test.accumulation.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
public class PpsrRollbackDetailsDto implements Serializable {

    private static final long serialVersionUID = -705317322278983966L;

    private Long msisdn;

    private String orderId;

    private String externalId;

    private String parentPoAdded;

    private String parentPoDeleted;

    private String rollbackScenario;

    private String rollbackSubScenario;

    private String edaScenario;

    private String edaSetValue;

    private String epcGroupIdAdded;

    private String epcGroupIdDeleted;

    private Long price;

    private String parentOffersAdded;

    private String childOffersAdded;

    private String rulesetName;

    private String channel;

    private String offerDetails;

    private String maxPreviousDateEda;

    private Boolean isRenewal;

    private String scapRequest;

    private  String notificationExpDate;

    private  String notificationStatus;

    private String donorMsisdn;

    private  String notificationStartDate;

    private  String shortCode;

    private  String sid;

    private String serviceRegistryId;

    private String standaloneOffersAdded;

    private String dormantStatus;

    private String offersExpiryDate;

    private String roamingStatus;

    private String oldRenewalEntry;

    private String serviceFeeExpiryDateRelative;

    private String supervisionExpiryDateRelative;

    private String standaloneDaAdded;

    private String ucAdded;

    private String ucDetails;

    private String daDetails;

    private String standaloneOfferDetails;

    private Boolean isMppDeletionScenario;

    private Long transferAmount;

    private String notificationTextSuccess;

    private String otherRequestParams;

    private String notificationParam;

    private Boolean isFlowCompleted;

}
