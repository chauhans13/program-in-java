package test.accumulation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * <tt>Item</tt> Item contains all the details of Subscription Parameter that will be needed
 * for subscription renewal ,activation and also for change details.
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Item implements Serializable {

    private static final long serialVersionUID = 3170507527821123327L;

    @NotNull
    private Long id;

    @NotNull(message = "orderType not null")
    private String orderType;

    @NotNull(message = "action not null")
    private String action;

    @NotNull(message = "productOffering not null")
    private ProductOffering productOffering;

    private List<Attribute> attrs;

    private String imsi;

    private String poid;

    private Double subscriptionPrice;

    private String serviceRegistryId;

    private String activationDate;

    private String subscriberLocation;

    private String billCycleId;

    private String channel;

    private String reason;

    private String newBillCycleId;

    private Long newMsisdn;

    private String newContractId;

    private String newCustomerId;

    private List<Item> childInfo;

    private String offer;

    private String da;

    private String ua;

    private String ut;

    private String tps;

    private String nextBillCycleDate;

    private Boolean isParent;

}
