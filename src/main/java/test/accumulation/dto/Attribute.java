package test.accumulation.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class Attribute implements Serializable {

    private static final long serialVersionUID = 3170507527821123327L;

    @NotNull(message = "attr.name not null")
    private String name;

    @NotNull(message = "attr.value not null")
    private String value;
}
