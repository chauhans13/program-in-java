package test.accumulation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfferAttribute {

    private String attributeName;
    private String attributeUpdateAction;
    private String attributeValueString;
    private String attributeValueInteger;
    private Object attributeSource;
}
