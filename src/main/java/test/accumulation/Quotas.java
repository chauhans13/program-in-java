package test.accumulation;



import test.accumulation.dto.PpsrProductCsElementDto;

import java.util.LinkedHashMap;
import java.util.Map;

public class Quotas {



    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap3;
    Map<String, Map<String, Long>> sourceQuotaMap3;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap4;
    Map<String, Map<String, Long>> sourceQuotaMap4;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap5;
    Map<String, Map<String, Long>> sourceQuotaMap5;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap6;
    Map<String, Map<String, Long>> sourceQuotaMap6;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap7;
    Map<String, Map<String, Long>> sourceQuotaMap7;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap8;
    Map<String, Map<String, Long>> sourceQuotaMap8;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap9;
    Map<String, Map<String, Long>> sourceQuotaMap9;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap10;
    Map<String, Map<String, Long>> sourceQuotaMap10;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap11;
    Map<String, Map<String, Long>> sourceQuotaMap11;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap12;
    Map<String, Map<String, Long>> sourceQuotaMap12;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap13;
    Map<String, Map<String, Long>> sourceQuotaMap13;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap14;
    Map<String, Map<String, Long>> sourceQuotaMap14;

    Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap15;
    Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap15;
    public Map<String, Map<String, Long>> getSourceQuotaMap3() {
        return sourceQuotaMap3;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap3() {
        return targetQuotaMap3;
    }

    /**
     *  output:
     *  Use case : 3
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSN 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TN: 1G
     *        Child  CTN: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TN: 2G eg SN + TN
     *        Child CTN: 4G eg CSN + CTN
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap3(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);
      /*  csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("3");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);*/
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);

        this.targetQuotaMap3 = targetQuotaMap;
    }

    public void setSourceQuotaMap3(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("NightQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap3 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap4() {
        return sourceQuotaMap4;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap4() {
        return targetQuotaMap4;
    }

    /**
     *  output:
     *  Use case : 4
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSN 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TN: 1G
     *        Child  CTL: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TN: 4G eg SN + CSN + TN
     *        Child CTL: 2G eg TL
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap4(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);
      /*  csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("3");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);*/
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);

        this.targetQuotaMap4 = targetQuotaMap;
    }

    public void setSourceQuotaMap4(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("NightQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap4 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap5() {
        return sourceQuotaMap5;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap5() {
        return targetQuotaMap5;
    }

    /**
     *  output:
     *  Use case : 5
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSN 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TL: 1G
     *        Child  CTN: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TL: 1G eg TL
     *        Child CTN: 5G eg SN + CSN + CTN
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap5(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);
      /*  csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("3");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);*/
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);

        this.targetQuotaMap5 = targetQuotaMap;
    }

    public void setSourceQuotaMap5(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("NightQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap5 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap6() {
        return sourceQuotaMap6;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap6() {
        return targetQuotaMap6;
    }

    /**
     *  output:
     *  Use case : 6
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSN 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TN: 1G
     *        Child  CTL: 2G
     *        Child  CTL: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TN: 4G eg SN + CSN + TN
     *        Child CTL: 2G eg CTL
     *        Child CTL: 2G eg CTL
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap6(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_5D",targetQuota);

        this.targetQuotaMap6 = targetQuotaMap;
    }

    public void setSourceQuotaMap6(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("NightQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap6 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap7() {
        return sourceQuotaMap7;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap7() {
        return targetQuotaMap7;
    }

    /**
     *  output:
     *  Use case : 7
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSL 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TN: 1G
     *        Child  CTL: 2G
     *        Child  CTL: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TN: 2G eg SN + TN
     *        Child CTL: 4G eg CSL + CTL
     *        Child CTL: 2G eg CTL
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap7(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);

        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_5D",targetQuota);
        this.targetQuotaMap7 = targetQuotaMap;
    }

    public void setSourceQuotaMap7(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("LocalQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap7 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap8() {
        return sourceQuotaMap8;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap8() {
        return targetQuotaMap8;
    }

    /**
     *  output:
     *  Use case : 8
     *  Source:
     *        parent SM: 1G
     *        Parent SN: 1G
     *        Child  CSL: 2G
     *        Child  CSL: 2G
     *  Target:
     *        Parent TM: 1G
     *        Parent TN: 1G
     *        Child  CTL: 2G
     *        Child  CTL: 2G
     *  Output:
     *        Parent TM: 2G eg SM + TM
     *        Parent TN: 2G eg SN + TN
     *        Child CTL: 4G eg CSL + CTL
     *        Child CTL: 4G eg CSL + CTL
     * @param targetQuotaMap
     */

    public void setTargetQuotaMap8(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);

        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_5D",targetQuota);
        this.targetQuotaMap8 = targetQuotaMap;
    }

    public void setSourceQuotaMap8(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("LocalQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("LocalQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_20D",sourceQuota);

        this.sourceQuotaMap8 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap9() {
        return sourceQuotaMap9;
    }


    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap9() {
        return targetQuotaMap9;
    }

    public void setTargetQuotaMap9(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota", csTable);
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("NightQuota");
        targetQuota.put("NightQuota",csTable);

        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30082");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);


        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_11D",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30083");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("Rollover");
        targetQuota.put("Rollover",csTable);
        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_4D",targetQuota);
       /* targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30084");subElement.setValue("2");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("LocalQuota");
        targetQuota.put("LocalQuota",csTable);

        targetQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_5D",targetQuota);*/
        this.targetQuotaMap9 = targetQuotaMap;
    }

    public void setSourceQuotaMap9(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuota.put("NightQuota",1l);
        sourceQuota.put("Rollover",1l);
        sourceQuotaMap.put("PO_ADO_COM_ROM_MID_EST_5GB_10D",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("LocalQuota",2l);
        sourceQuotaMap.put("PO_ADO_ROM_MIDEST_UNLI_10GB_15D",sourceQuota);

        this.sourceQuotaMap9 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap10() {
        return sourceQuotaMap10;
    }
    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap10() {
        return targetQuotaMap10;
    }
    /**
     *
     *  Input: CVM Dynamic
     *  Use case : 10
     *  Source:
     *        child SOURCE_4GQUOTA:        1G
     *        Child SOURCE_AppQuota:       1G
     *        child SOURCE_Data:           1G
     *        child SOURCE_DataBonusQuota: 1G
     *        Child SOURCE_DataLocalQuota: 1G
     *        Child SOURCE_DataMainQuota:  1G
     *        Child SOURCE_DataNightQuota: 1G
     *        Child SOURCE_FlatCall:       1G
     *        Child SOURCE_PulsaMoney:     1G
     *        Child SOURCE_SMSAllnet:      1G
     *        Child SOURCE_SMSOnNet:       1G
     *        Child SOURCE_VoiceAllNet:    1G
     *        Child SOURCE_VoiceOffNet:    1G
     *        Child SOURCE_VoiceOnNet:     1G
     *  Target:
     *        child TARGET_4GQUOTA:        1G
     *        Child TARGET_AppQuota:       1G
     *        child TARGET_Data:           1G
     *        child TARGET_DataBonusQuota: 1G
     *        Child TARGET_DataLocalQuota: 1G
     *        Child TARGET_DataMainQuota:  1G
     *        Child TARGET_DataNightQuota: 1G
     *        Child TARGET_FlatCall:       1G
     *        Child TARGET_PulsaMoney:     1G
     *        Child TARGET_SMSAllnet:      1G
     *        Child TARGET_SMSOnNet:       1G
     *        Child TARGET_VoiceAllNet:    1G
     *        Child TARGET_VoiceOffNet:    1G
     *        Child TARGET_VoiceOnNet:     1G
     *  Output:
     *        child TARGET_4GQUOTA:        2G Eg: SOURCE_4GQUOTA + TARGET_4GQUOTA
     *        Child TARGET_AppQuota:       2G Eg: SOURCE_AppQuota + TARGET_AppQuota
     *        child TARGET_Data:           2G Eg: SOURCE_Data + TARGET_Data
     *        child TARGET_DataBonusQuota: 2G Eg: SOURCE_DataBonusQuota + TARGET_DataBonusQuota
     *        Child TARGET_DataLocalQuota: 2G Eg: SOURCE_DataLocalQuota + TARGET_DataLocalQuota
     *        Child TARGET_DataMainQuota:  2G Eg: SOURCE_DataMainQuota + TARGET_DataMainQuota
     *        Child TARGET_DataNightQuota: 2G Eg: SOURCE_DataNightQuota + TARGET_DataNightQuota
     *        Child TARGET_FlatCall:       2G Eg: SOURCE_FlatCall + TARGET_FlatCall
     *        Child TARGET_PulsaMoney:     2G Eg: SOURCE_PulsaMoney + TARGET_PulsaMoney
     *        Child TARGET_SMSAllnet:      2G Eg: SOURCE_SMSAllnet + TARGET_SMSAllnet
     *        Child TARGET_SMSOnNet:       2G Eg: SOURCE_SMSOnNet + TARGET_SMSOnNet
     *        Child TARGET_VoiceAllNet:    2G Eg: SOURCE_VoiceAllNet + TARGET_VoiceAllNet
     *        Child TARGET_VoiceOffNet:    2G Eg: SOURCE_VoiceOffNet + TARGET_VoiceOffNet
     *        Child TARGET_VoiceOnNet:     2G Eg: SOURCE_VoiceOnNet + TARGET_VoiceOnNet
     * @param targetQuotaMap
     */
    public void setTargetQuotaMap10(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("4GQUOTA");
        targetQuota.put("4GQUOTA", csTable);
        targetQuotaMap.put("PO_ADO_CVM_4GQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121572");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("AppQuota");
        targetQuota.put("AppQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_AppQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30082");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("Data");
        targetQuota.put("Data",csTable);
        targetQuotaMap.put("PO_ADO_CVM_Data",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121574");subElement.setId("30083");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataBonusQuota");
        targetQuota.put("DataBonusQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataBonusQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121575");subElement.setId("30084");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataLocalQuota");
        targetQuota.put("DataLocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataLocalQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121576");subElement.setId("30085");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataMainQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121577");subElement.setId("30086");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataNightQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121578");subElement.setId("30087");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("FlatCall");
        targetQuota.put("FlatCall",csTable);
        targetQuotaMap.put("PO_ADO_CVM_FlatCall",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121579");subElement.setId("30088");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("PulsaMoney");
        targetQuota.put("PulsaMoney",csTable);
        targetQuotaMap.put("PO_ADO_CVM_PulsaMoney",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121580");subElement.setId("30089");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121581");subElement.setId("30090");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSOnNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("1215782");subElement.setId("30091");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);



        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121583");subElement.setId("30092");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceAllNet",targetQuota);


        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121584");subElement.setId("30093");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOffNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121585");subElement.setId("30094");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOnNet",targetQuota);

        this.targetQuotaMap10 = targetQuotaMap;
    }

    public void setSourceQuotaMap10(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("4GQUOTA",1l);
        sourceQuotaMap.put("PO_ADO_CVM_4GQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("AppQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_AppQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("Data",1l);
        sourceQuotaMap.put("PO_ADO_CVM_Data",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataBonusQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataBonusQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataLocalQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataLocalQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataMainQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataNightQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataNightQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("FlatCall",1l);
        sourceQuotaMap.put("PO_ADO_CVM_FlatCall",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("PulsaMoney",1l);
        sourceQuotaMap.put("PO_ADO_CVM_PulsaMoney",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSOnNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceAllNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceAllNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOffNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOffNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOnNet",sourceQuota);

        this.sourceQuotaMap10 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap11() {
        return sourceQuotaMap11;
    }

    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap11() {
        return targetQuotaMap11;
    }
    public void setTargetQuotaMap11(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("4GQUOTA");
        targetQuota.put("4GQUOTA", csTable);
        targetQuotaMap.put("PO_ADO_CVM_4GQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121572");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("AppQuota");
        targetQuota.put("AppQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_AppQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30082");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("Data");
        targetQuota.put("Data",csTable);
        targetQuotaMap.put("PO_ADO_CVM_Data",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121574");subElement.setId("30083");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataBonusQuota");
        targetQuota.put("DataBonusQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataBonusQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121575");subElement.setId("30084");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataLocalQuota");
        targetQuota.put("DataLocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataLocalQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121576");subElement.setId("30085");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataMainQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121577");subElement.setId("30086");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataNightQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121578");subElement.setId("30087");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("FlatCall");
        targetQuota.put("FlatCall",csTable);
        targetQuotaMap.put("PO_ADO_CVM_FlatCall",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121579");subElement.setId("30088");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("PulsaMoney");
        targetQuota.put("PulsaMoney",csTable);
        targetQuotaMap.put("PO_ADO_CVM_PulsaMoney",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121580");subElement.setId("30089");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121581");subElement.setId("30090");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSOnNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("1215782");subElement.setId("30091");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);



        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121583");subElement.setId("30092");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceAllNet",targetQuota);


        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121584");subElement.setId("30093");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOffNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121585");subElement.setId("30094");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOnNet",targetQuota);

        this.targetQuotaMap11 = targetQuotaMap;
    }

    public void setSourceQuotaMap11(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("4GQUOTA",1l);
        sourceQuotaMap.put("PO_ADO_CVM_4GQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("AppQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_AppQuota",sourceQuota);

        /*sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("Data",1l);
        sourceQuotaMap.put("PO_ADO_CVM_Data",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataBonusQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataBonusQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataLocalQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataLocalQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataMainQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataNightQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataNightQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("FlatCall",1l);
        sourceQuotaMap.put("PO_ADO_CVM_FlatCall",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("PulsaMoney",1l);
        sourceQuotaMap.put("PO_ADO_CVM_PulsaMoney",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSOnNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceAllNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceAllNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOffNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOffNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOnNet",sourceQuota);*/

        this.sourceQuotaMap11 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap12() {
        return sourceQuotaMap12;
    }

    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap12() {
        return targetQuotaMap12;
    }
    public void setTargetQuotaMap12(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121571");subElement.setId("30080");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("4GQUOTA");
        targetQuota.put("4GQUOTA", csTable);
        targetQuotaMap.put("PO_ADO_CVM_4GQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121572");subElement.setId("30081");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("AppQuota");
        targetQuota.put("AppQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_AppQuota",targetQuota);

        /*targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121573");subElement.setId("30082");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("Data");
        targetQuota.put("Data",csTable);
        targetQuotaMap.put("PO_ADO_CVM_Data",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121574");subElement.setId("30083");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataBonusQuota");
        targetQuota.put("DataBonusQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataBonusQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121575");subElement.setId("30084");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataLocalQuota");
        targetQuota.put("DataLocalQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataLocalQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121576");subElement.setId("30085");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataMainQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121577");subElement.setId("30086");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_DataNightQuota",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121578");subElement.setId("30087");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("FlatCall");
        targetQuota.put("FlatCall",csTable);
        targetQuotaMap.put("PO_ADO_CVM_FlatCall",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121579");subElement.setId("30088");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("PulsaMoney");
        targetQuota.put("PulsaMoney",csTable);
        targetQuotaMap.put("PO_ADO_CVM_PulsaMoney",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121580");subElement.setId("30089");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121581");subElement.setId("30090");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSOnNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("1215782");subElement.setId("30091");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMSAllnet",targetQuota);



        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121583");subElement.setId("30092");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceAllNet",targetQuota);


        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121584");subElement.setId("30093");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOffNet",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("121585");subElement.setId("30094");subElement.setValue("1");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VoiceOnNet",targetQuota);*/

        this.targetQuotaMap12 = targetQuotaMap;
    }

    public void setSourceQuotaMap12(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("4GQUOTA",1l);
        sourceQuotaMap.put("PO_ADO_CVM_4GQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("AppQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_AppQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("Data",1l);
        sourceQuotaMap.put("PO_ADO_CVM_Data",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataBonusQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataBonusQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataLocalQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataLocalQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataMainQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataNightQuota",1l);
        sourceQuotaMap.put("PO_ADO_CVM_DataNightQuota",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("FlatCall",1l);
        sourceQuotaMap.put("PO_ADO_CVM_FlatCall",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("PulsaMoney",1l);
        sourceQuotaMap.put("PO_ADO_CVM_PulsaMoney",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSOnNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceAllNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceAllNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOffNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOffNet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSAllnet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_SMSAllnet",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOnNet",1l);
        sourceQuotaMap.put("PO_ADO_CVM_VoiceOnNet",sourceQuota);

        this.sourceQuotaMap12 = sourceQuotaMap;
    }

    public Map<String, Map<String, Long>> getSourceQuotaMap13() {
        return sourceQuotaMap13;
    }

    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap13() {
        return targetQuotaMap13;
    }
    /**
     * CVM
     * @param targetQuotaMap
     */
    public void setTargetQuotaMap13(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("127524");subElement.setId("30158");subElement.setValue("20");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOffNet");
        targetQuota.put("SMSOffNet", csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_OFFNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("124903");subElement.setId("30152");subElement.setValue("2147483648");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125041");subElement.setId("30145");subElement.setValue("600");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ALLNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125040");subElement.setId("30146");subElement.setValue("100");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ONNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125043");subElement.setId("30143");subElement.setValue("300000");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ONNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125039");subElement.setId("30147");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ALLNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("124902");subElement.setId("30151");subElement.setValue("8589934592");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_MAINQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125042");subElement.setId("30144");subElement.setValue("30000");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_OFFNET",targetQuota);

        this.targetQuotaMap13 = targetQuotaMap;
    }

    public void setSourceQuotaMap13(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOffNet",20l);
        sourceQuotaMap.put("PO_ADO_CVM_SMS_OFFNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataNightQuota",2147483648l);
        sourceQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceAllNet",600l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_ALLNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOnNet",100l);
        sourceQuotaMap.put("PO_ADO_CVM_SMS_ONNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOnNet",300000l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_ONNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",8589934592l);
        sourceQuotaMap.put("PO_ADO_CVM_MAINQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOffNet",30000l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_OFFNET",sourceQuota);

        this.sourceQuotaMap13 = sourceQuotaMap;
    }


    public Map<String, Map<String, Long>> getSourceQuotaMap14() {
        return sourceQuotaMap14;
    }

    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap14() {
        return targetQuotaMap14;
    }
    /**
     * CVM
     * @param targetQuotaMap
     */
    public void setTargetQuotaMap14(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("127524");subElement.setId("30158");subElement.setValue("20");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOffNet");
        targetQuota.put("SMSOffNet", csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_OFFNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("124903");subElement.setId("30152");subElement.setValue("2147483648");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125041");subElement.setId("30145");subElement.setValue("600");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ALLNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125040");subElement.setId("30146");subElement.setValue("100");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ONNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125043");subElement.setId("30143");subElement.setValue("300000");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ONNET",targetQuota);

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125039");subElement.setId("30147");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ALLNET",targetQuota);

        /*targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("124902");subElement.setId("30151");subElement.setValue("8589934592");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_MAINQUOTA",targetQuota);*/

        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125042");subElement.setId("30144");subElement.setValue("30000");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_OFFNET",targetQuota);

        this.targetQuotaMap14 = targetQuotaMap;
    }

    public void setSourceQuotaMap14(Map<String, Map<String, Long>> sourceQuotaMap) {
        Map<String, Long> sourceQuota = null;
        sourceQuotaMap = new LinkedHashMap<>();

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOffNet",20l);
        sourceQuotaMap.put("PO_ADO_CVM_SMS_OFFNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataNightQuota",2147483648l);
        sourceQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceAllNet",600l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_ALLNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("SMSOnNet",100l);
        sourceQuotaMap.put("PO_ADO_CVM_SMS_ONNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOnNet",300000l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_ONNET",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("DataMainQuota",8589934592l);
        sourceQuotaMap.put("PO_ADO_CVM_MAINQUOTA",sourceQuota);

        sourceQuota = new LinkedHashMap<>();
        sourceQuota.put("VoiceOffNet",30000l);
        sourceQuotaMap.put("PO_ADO_CVM_VOICE_OFFNET",sourceQuota);

        this.sourceQuotaMap14 = sourceQuotaMap;
    }


    /*
       CVM Bounds quota testing
     */

    public Map<String, Map<String, PpsrProductCsElementDto>> getSourceQuotaMap15() {
        return sourceQuotaMap15;
    }

    public Map<String, Map<String, PpsrProductCsElementDto>> getTargetQuotaMap15() {
        return targetQuotaMap15;
    }
    /**
     * CVM
     * @param targetQuotaMap
     */
    public void setTargetQuotaMap15(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap) {
        Map<String, PpsrProductCsElementDto> targetQuota = null;
        //----------1nd offer and Da Value ---------
        targetQuotaMap = new LinkedHashMap<>();
        targetQuota = new LinkedHashMap<>();
        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;
        csTable = new PpsrProductCsElementDto();
        csTable.setId("125039");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30147");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSAllnet");
        targetQuota.put("SMSAllnet", csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ALLNET",targetQuota);
        //----------2nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("125042");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30144");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOffNet");
        targetQuota.put("VoiceOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_OFFNET",targetQuota);

        //----------3nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        subElement = new PpsrProductCsElementDto();
        csTable.setId("125041");subElement.setId("30145");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceAllNet");
        targetQuota.put("VoiceAllNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ALLNET",targetQuota);
        //----------4nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("132679");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30151");subElement.setValue("5368709120");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        targetQuota.put("DataMainQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_MAINQUOTA_NOTIF",targetQuota);
       //----------5nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("125043");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30143");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("VoiceOnNet");
        targetQuota.put("VoiceOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_VOICE_ONNET",targetQuota);
        //----------6nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("125040");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30146");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOnNet");
        targetQuota.put("SMSOnNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_ONNET",targetQuota);
        //----------7nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("124903");
        subElement = new PpsrProductCsElementDto();
       subElement.setId("30152");subElement.setValue("5368709120");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        targetQuota.put("DataNightQuota",csTable);
        targetQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",targetQuota);
        //----------8nd offer and Da Value ---------
        targetQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        csTable.setId("127524");
        subElement = new PpsrProductCsElementDto();
        subElement.setId("30158");subElement.setValue("0");
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("SMSOffNet");
        targetQuota.put("SMSOffNet",csTable);
        targetQuotaMap.put("PO_ADO_CVM_SMS_OFFNET",targetQuota);

        this.targetQuotaMap15 = targetQuotaMap;
    }

    public void setSourceQuotaMap15(Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap) {

        Map<String, PpsrProductCsElementDto> sourceQuota = null;
        //----------1nd offer and Da Value ---------
        sourceQuotaMap = new LinkedHashMap<>();
        sourceQuota = new LinkedHashMap<>();

        PpsrProductCsElementDto csTable = null;
        PpsrProductCsElementDto subElement = null;

        csTable = new PpsrProductCsElementDto();
        // set offer
        csTable.setId("132679");
        subElement = new PpsrProductCsElementDto();
        //set DA ID
        subElement.setId("30151");
        // Set DA quota Value
        subElement.setValue("21474836480");
        // add DA object
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataMainQuota");
        sourceQuota.put("DataMainQuota", csTable);
        sourceQuotaMap.put("PO_ADO_CVM_MAINQUOTA_NOTIF",sourceQuota);

        //----------2nd offer and Da Value ---------
        sourceQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        // set offer
        csTable.setId("124903");
        subElement = new PpsrProductCsElementDto();
        //set DA ID
        subElement.setId("30152");
        // Set DA quota Value
        subElement.setValue("10737418240");
        // add DA object
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DataNightQuota");
        sourceQuota.put("DataNightQuota", csTable);
        sourceQuotaMap.put("PO_ADO_CVM_NIGHTQUOTA",sourceQuota);

        //----------3nd offer and Da Value ---------
        sourceQuota = new LinkedHashMap<>();
        csTable = new PpsrProductCsElementDto();
        // set offer
        csTable.setId("132844");
        subElement = new PpsrProductCsElementDto();
        //set DA ID
        subElement.setId("30216");
        // Set DA quota Value
        subElement.setValue("5368709120");
        // add DA object
        csTable.setPpsrProductCsElementDto(subElement);
        csTable.setCfssSpecificationSubType("DATABONUS");
        sourceQuota.put("DATABONUS", csTable);
        sourceQuotaMap.put("PO_ADO_CVM_DATABONUS",sourceQuota);

        //----------4nd offer and Da Value ---------
        this.sourceQuotaMap15 = sourceQuotaMap;
    }
}
