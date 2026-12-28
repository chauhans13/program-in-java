package test.accumulation.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class OfferTreeAtrribute {
    private String serviceProvider;
    List<OfferUpdateAtribute> treeMapAttributes;
}
