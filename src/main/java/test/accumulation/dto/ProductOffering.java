package test.accumulation.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class ProductOffering implements Serializable {

    private static final long serialVersionUID = 3170507527821123327L;

    private String id;

    private String serviceRegistryId;
}
