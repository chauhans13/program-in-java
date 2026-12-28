package kafka.bean;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.io.Serializable;
import java.util.Calendar;

@Getter
@Setter
@ToString
@Builder
public class PPSRTransactionDTO implements Serializable {
    private String transactionId;
    @Temporal(TemporalType.TIMESTAMP)
    private Calendar startTime;
    @Temporal(TemporalType.TIMESTAMP)
    private Calendar endTime;
    private String status;
    private String scenario;
    private String subScenario;
    private String serverName;
    private String processServerName;
    private String duplicateOrderId;
    private String orderSubType;
    private String msisdn;
    private String externalId;
    private String channel;
    private String sof;
    private String orderPayload;
    private String reason;


}
