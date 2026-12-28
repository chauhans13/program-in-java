package test.accumulation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
public class Offer {

    private String offerId;
    private String productId;
    private String gProductId;
    private boolean template;
    private String updateAction;
    private Object startDate;
    private String offerState;
    private String startDateTimeRelative;
    private Object expiryDateTime;
    private Object expiryDate;
    private String offerType;
    private Integer expiryDays;
    private List<OfferAttribute> attributes;
    private List<OfferServiceProvider> serviceProviders;
    private List<DedicatedAccount> dedicatedAccounts;
    private List<UsageThreshold> uts;
    private List<UsageCounter> ucs;
    private Object productOfferingName;
    private Object startDateTime;
    private String quotaName;

    public Offer(String offerId) {
        this.offerId = offerId;
    }
}
