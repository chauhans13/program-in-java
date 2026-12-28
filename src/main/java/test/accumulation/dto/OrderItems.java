package test.accumulation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * <tt>OrderItems</tt> Order contains item which holds details for subscription.
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderItems implements Serializable {

    private static final long serialVersionUID = 3170507527821123327L;

    private Item item;
}
