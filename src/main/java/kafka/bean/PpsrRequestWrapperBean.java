package kafka.bean;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Calendar;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PpsrRequestWrapperBean implements Serializable {
    private static final long serialVersionUID = -2517575012979407772L;
//    Logger circleLogger;
    String jsonBody;
    Calendar startTime;
    String rid;
    String apiName;
    String referenceNumber;
    String batchNo;
    PPSRTransactionDTO ppsrTransactionDTO;
    String total;
}
