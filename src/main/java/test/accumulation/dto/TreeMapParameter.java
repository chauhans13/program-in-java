package test.accumulation.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TreeMapParameter {
    private String treeParameterName;
    private String treeParameterUpdateAction;
    private Long treeParameterValueInteger;
    private String treeParameterValueString;
    private TreeParameterValueDecimal treeParameterValueDecimal;
    private String source;
}
