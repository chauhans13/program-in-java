package test.accumulation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <tt>SubscriptionRequest</tt> bean contains details
 * for subscription changes(ADD/RENEW/DELETE/Renewal Response).
 */
@Getter
@Setter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
    public class SubscriptionRequest implements Serializable {

    private static final long serialVersionUID = -7053173222989423966L;

    @NotNull(message = "msisdn cannot be null")
    private Long msisdn;

    private String subscriberType;

    private String imsi;

    @NotNull(message = "transactionID cannot be null")
    private String transactionId;

    private String customerId;

    private String contractId;
    
    private String serviceRegistryId;

    @NotNull(message = "dateTime cannot be null")
    private String dateTime;

    private String orderId;

    @NotNull(message = "requestType cannot be null")
    private String requestType;

    @NotNull(message = "requestId cannot be null")
    private String requestId;

    private Integer responseCode;

    private String responseDescription;

    private String status;

    private Double subscriptionPrice;

    private String subscriberLocation;

    private String externalId;

    private String action;

    private String poid;

    private String activationDate;

    private String reason;

    private String source;

    private short billCycleId;

    private String scenario;

    private Boolean isRenewal;

    private List<OrderItems> orderItems;

    private List<Attribute> attrs;

    private String createdBy;

    private String roamingScenario;

    private String epcGroupId;

    private String dormantStatus;

    private String expiryDate;
    
    private String subScenario;
    
    private AddOnRenewal addOnRenewal;
    
    private String consentConfirmationDateTime;
    
    private String originHostName;
    
    private String consentConfirmation;

    /**
     * user in case of package bundling i.e. PREACT1 / PREACT2
     */
    private String packageBundlingType;

    /**
     * For Freedom Long Life UC
     */
    private short renewalNoChargeCount;

    private PpsrRollbackDetailsDto ppsrRollbackDetails;
    
    /*
     * For TDR Completion Report
     */
    private String reqID;
    private String requester;
    private String orderType;
    private String description;
    private String run;
    private String offerList;
    private String daList;
    private String segmentationOffer;

    private String claimScenario;

    private String cvmDynamicQuotas;

    private String oldExternalId;

    private String cgi;

    private String smsMessage;

    private String standaloneDaProvisioned;
    
    private LocalDateTime provLocalDateTime;

    private String standaloneUaProvisioned;

    private String standaloneUcProvisioned;

    private String bkOffersToDelete;
    
    private String sourceBundlingPOID;

}

