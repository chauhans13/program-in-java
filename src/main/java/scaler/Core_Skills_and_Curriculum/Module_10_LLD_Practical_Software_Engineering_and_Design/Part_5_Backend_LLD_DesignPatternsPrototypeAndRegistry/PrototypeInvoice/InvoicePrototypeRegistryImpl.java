package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeInvoice;

import java.util.HashMap;
import java.util.Map;

public class InvoicePrototypeRegistryImpl implements InvoicePrototypeRegistry{
    private final Map<InvoiceType,Invoice> invoicePrototypes = new HashMap<>();
    @Override
    public void addPrototype(Invoice user) {
        invoicePrototypes.put(user.getType(),user);
    }

    @Override
    public Invoice getPrototype(InvoiceType type) {
        return invoicePrototypes.get(type);
    }

    @Override
    public Invoice clone(InvoiceType type) {
        Invoice prototype = invoicePrototypes.get(type);
        if(prototype == null)
            throw  new IllegalArgumentException("No prototype invoice avaliable for "+ type.name());
        return prototype.cloneObject();
    }
}
