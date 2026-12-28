package test.accumulation.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@ToString
public class AddOnRenewal implements Serializable {

    private static final long serialVersionUID = -7053179762989423966L;

    private String id;
    private String state;
    private String externalOrderID;
    private List<Item> items;
    private List<Attribute> relatedObjects;
    private List<Attribute> itemAttributes;
    private String responseDate;
    private String requestId;
    private String source;
    private String createdBy;
    private String description;
    private String requestedCompletionDate;
    private String requester;
    private String errorCode;
    private String errorDesc;

    @Getter
    @Setter
    @ToString
    public class ProductPrice implements Serializable {

        private static final long serialVersionUID = -7053179762989423966L;
        private String id;
        private String name;
        private String description;
        private List<Attribute> characteristics;
    }

    @Getter
    @Setter
    @ToString
    public class OrderItemDetails implements Serializable {

        private static final long serialVersionUID = -7053179762989423966L;
        private List<Attribute> productCharacteristics;
        private List<ProductPrice> productPrice;
    }

    @Getter
    @Setter
    @ToString
    public class Item implements Serializable {

        private static final long serialVersionUID = -7053179762989423966L;
        private String id;
        private String action;
        private String itemCode;
        private OrderItemDetails orderItemDetails;
        private String orderitemtype;
        private String serviceRegistryId;
        private List<Attribute> itemAttributes;
    }

}




