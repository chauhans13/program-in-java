package test.accumulation;



import org.apache.commons.collections4.MapUtils;
import test.accumulation.dto.DedicatedAccount;
import test.accumulation.dto.Offer;
import test.accumulation.dto.PpsrProductCsElementDto;
import test.accumulation.dto.PpsrProductRolloverRulesetMappingDto;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class QuotaAccumulator {

    public static void main(String[] args) {

        Quotas quotas = new Quotas();
        Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap = null;
       // Map<String, Map<String, Long>> sourceQuotaMap = null;
        Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap = null;
        List<Integer> useCase = new ArrayList<>();
        /*useCase.add(3);
        useCase.add(4);
        useCase.add(5);
        useCase.add(6);
        useCase.add(7);
        useCase.add(8);
        useCase.add(9);
        useCase.add(10);
        useCase.add(11);
        useCase.add(12);
        useCase.add(13);*/
        useCase.add(15);
        executeUsecae(useCase, targetQuotaMap, sourceQuotaMap);
        //executeUsecaeJava8(useCase, targetQuotaMap, sourceQuotaMap);
//DataMainQuota|NightQuota|LocalQuota
        //addMissingQuotaInSourceToTarget(getNormalRolloverMapping(),"DataMainQuota");

    }
    private static void executeUsecaeJava8(List<Integer> useCase, Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap, Map<String, Map<String, Long>> sourceQuotaMap) {
        Quotas quotas = new Quotas();
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping;
        for (Integer number : useCase) {
            switch (number) {
                //Case statements
                case 3:
                    quotas.setTargetQuotaMap3(targetQuotaMap);
                    quotas.setSourceQuotaMap3(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap3 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap3(), quotas.getSourceQuotaMap3(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 3 --------------------------------------");
                    for (String po : accumulateQuotaMap3.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap3.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 4:
                    quotas.setTargetQuotaMap4(targetQuotaMap);
                    quotas.setSourceQuotaMap4(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap4 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap4(), quotas.getSourceQuotaMap4(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 4 --------------------------------------");
                    for (String po : accumulateQuotaMap4.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap4.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 5:
                    quotas.setTargetQuotaMap5(targetQuotaMap);
                    quotas.setSourceQuotaMap5(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap5 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap5(), quotas.getSourceQuotaMap5(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 5--------------------------------------");
                    for (String po : accumulateQuotaMap5.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap5.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 6:
                    quotas.setTargetQuotaMap6(targetQuotaMap);
                    quotas.setSourceQuotaMap6(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap6 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap6(), quotas.getSourceQuotaMap6(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 6 --------------------------------------");
                    for (String po : accumulateQuotaMap6.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap6.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 7:
                    quotas.setTargetQuotaMap7(targetQuotaMap);
                    quotas.setSourceQuotaMap7(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap7 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap7(), quotas.getSourceQuotaMap7(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 7 --------------------------------------");
                    for (String po : accumulateQuotaMap7.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap7.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 8:
                    quotas.setTargetQuotaMap8(targetQuotaMap);
                    quotas.setSourceQuotaMap8(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap8 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap8(), quotas.getSourceQuotaMap8(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 8 --------------------------------------");
                    for (String po : accumulateQuotaMap8.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap8.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 9:
                    quotas.setTargetQuotaMap9(targetQuotaMap);
                    quotas.setSourceQuotaMap9(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap9 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap9(), quotas.getSourceQuotaMap9(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 9 --------------------------------------");
                    for (String po : accumulateQuotaMap9.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap9.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 10:
                    quotas.setTargetQuotaMap10(targetQuotaMap);
                    quotas.setSourceQuotaMap10(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap10 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap10(), quotas.getSourceQuotaMap10(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 10 --------------------------------------");
                    for (String po : accumulateQuotaMap10.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap10.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 11:
                    quotas.setTargetQuotaMap11(targetQuotaMap);
                    quotas.setSourceQuotaMap11(sourceQuotaMap);
                    rolloverMapping = getALLCVMRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap11 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap11(), quotas.getSourceQuotaMap11(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 11 --------------------------------------");
                    for (String po : accumulateQuotaMap11.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap11.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 12:
                    quotas.setTargetQuotaMap12(targetQuotaMap);
                    quotas.setSourceQuotaMap12(sourceQuotaMap);
                    rolloverMapping = getALLCVMRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap12 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap12(), quotas.getSourceQuotaMap12(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 12 --------------------------------------");
                    for (String po : accumulateQuotaMap12.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap12.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 13:
                    quotas.setTargetQuotaMap12(targetQuotaMap);
                    quotas.setSourceQuotaMap12(sourceQuotaMap);
                    rolloverMapping = getUsercase13CVMRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap13 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap13(), quotas.getSourceQuotaMap13(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 12 --------------------------------------");
                    for (String po : accumulateQuotaMap13.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap13.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 14:
                    quotas.setTargetQuotaMap14(targetQuotaMap);
                    quotas.setSourceQuotaMap14(sourceQuotaMap);
                    rolloverMapping = getUsercase14CVMRolloverMapping();

                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap14 = accumulateQuotasUsingJava8(
                            quotas.getTargetQuotaMap14(), quotas.getSourceQuotaMap14(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 12 --------------------------------------");
                    for (String po : accumulateQuotaMap14.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap14.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                //Default case statement
                default:
                    System.out.println("Not use =" + number);
            }
        }
    }

   /* private static Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotasUsingJava8(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap12, Map<String, Map<String, Long>> sourceQuotaMap12) {
    return null;
    }
*/
    private static void executeUsecae(List<Integer> useCase, Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap, Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap) {
        Quotas quotas = new Quotas();
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping;
        for (Integer number : useCase) {
            switch (number) {
                //Case statements
                case 3:
                    quotas.setTargetQuotaMap3(targetQuotaMap);
                    //quotas.setSourceQuotaMap3(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    //addMissingQuotaInSourceToTarget(new ArrayList<Offer>(),quotas.getSourceQuotaMap3(),quotas.getTargetQuotaMap3(),rolloverMapping);
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap3 = accumulateQuotas(
                            quotas.getTargetQuotaMap3(), quotas.getSourceQuotaMap3(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 3 --------------------------------------");
                    Map<String, Long> offerDaAndRemainingQuotaMap = new HashMap<>();
                    for (String po : accumulateQuotaMap3.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap3.get(po).entrySet()) {

                            PpsrProductCsElementDto productCS = entry.getValue();
                            String offerId = productCS.getId();
                            String daId = productCS.getPpsrProductCsElementDto().getId();
                            offerDaAndRemainingQuotaMap.put(offerId + "_" + daId,   Long.valueOf(productCS.getPpsrProductCsElementDto().getValue()));
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 4:
                    quotas.setTargetQuotaMap4(targetQuotaMap);
                   // quotas.setSourceQuotaMap4(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap4 = accumulateQuotas(
                            quotas.getTargetQuotaMap4(), quotas.getSourceQuotaMap4(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 4 --------------------------------------");
                    for (String po : accumulateQuotaMap4.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap4.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 5:
                    quotas.setTargetQuotaMap5(targetQuotaMap);
                    //quotas.setSourceQuotaMap5(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap5 = accumulateQuotas(
                            quotas.getTargetQuotaMap5(), quotas.getSourceQuotaMap5(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 5--------------------------------------");
                    for (String po : accumulateQuotaMap5.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap5.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 6:
                    quotas.setTargetQuotaMap6(targetQuotaMap);
                    //quotas.setSourceQuotaMap6(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap6 = accumulateQuotas(
                            quotas.getTargetQuotaMap6(), quotas.getSourceQuotaMap6(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 6 --------------------------------------");
                    for (String po : accumulateQuotaMap6.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap6.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 7:
                    quotas.setTargetQuotaMap7(targetQuotaMap);
                    //quotas.setSourceQuotaMap7(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap7 = accumulateQuotas(
                            quotas.getTargetQuotaMap7(), quotas.getSourceQuotaMap7(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 7 --------------------------------------");
                    for (String po : accumulateQuotaMap7.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap7.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 8:
                    quotas.setTargetQuotaMap8(targetQuotaMap);
                    //quotas.setSourceQuotaMap8(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap8 = accumulateQuotas(
                            quotas.getTargetQuotaMap8(), quotas.getSourceQuotaMap8(),rolloverMapping);
                    System.out.println("------------------------------ Use Case 8 --------------------------------------");
                    for (String po : accumulateQuotaMap8.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap8.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 9:
                    quotas.setTargetQuotaMap9(targetQuotaMap);
                   // quotas.setSourceQuotaMap9(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap9 = accumulateQuotas(
                            quotas.getTargetQuotaMap9(), quotas.getSourceQuotaMap9(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 9 --------------------------------------");
                    for (String po : accumulateQuotaMap9.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap9.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 10:
                    quotas.setTargetQuotaMap10(targetQuotaMap);
                   // quotas.setSourceQuotaMap10(sourceQuotaMap);
                    rolloverMapping = getNormalRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap10 = accumulateQuotas(
                            quotas.getTargetQuotaMap10(), quotas.getSourceQuotaMap10(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 10 --------------------------------------");
                    for (String po : accumulateQuotaMap10.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap10.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 11:
                    quotas.setTargetQuotaMap11(targetQuotaMap);
                   // quotas.setSourceQuotaMap11(sourceQuotaMap);
                    rolloverMapping = getALLCVMRolloverMapping();
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap11 = accumulateQuotas(
                            quotas.getTargetQuotaMap11(), quotas.getSourceQuotaMap11(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 11 --------------------------------------");
                    for (String po : accumulateQuotaMap11.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap11.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;

                case 12:
                    quotas.setTargetQuotaMap12(targetQuotaMap);
                   // quotas.setSourceQuotaMap12(sourceQuotaMap);
                    rolloverMapping = getALLCVMRolloverMapping();

                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap12 = accumulateQuotas(
                            quotas.getTargetQuotaMap12(), quotas.getSourceQuotaMap12(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 12 --------------------------------------");
                    for (String po : accumulateQuotaMap12.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap12.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 13:
                    quotas.setTargetQuotaMap13(targetQuotaMap);
                   // quotas.setSourceQuotaMap13(sourceQuotaMap);
                    rolloverMapping = getUsercase13CVMRolloverMapping();
                   // addMissingQuotaInSourceToTarget(new ArrayList<Offer>(),quotas.getSourceQuotaMap13(),quotas.getTargetQuotaMap3(),rolloverMapping);
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap13 = accumulateQuotas(
                            quotas.getTargetQuotaMap13(), quotas.getSourceQuotaMap13(),rolloverMapping);

                    System.out.println("------------------------------ Use Case 13 --------------------------------------");
                    for (String po : accumulateQuotaMap13.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap13.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                case 15:
                    // Bounds case
                    quotas.setTargetQuotaMap15(targetQuotaMap);
                    quotas.setSourceQuotaMap15(sourceQuotaMap);
                    rolloverMapping = getUsercase15CVMRolloverMapping();
                    // addMissingQuotaInSourceToTarget(new ArrayList<Offer>(),quotas.getSourceQuotaMap13(),quotas.getTargetQuotaMap3(),rolloverMapping);
                    Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotaMap15 = accumulateRemainingQuotaBaseUponRolloverMappingInfoTabl_1(
                            quotas.getSourceQuotaMap15(),quotas.getTargetQuotaMap15(),rolloverMapping,"Rebuy_Upgrade");

                    System.out.println("------------------------------ Use Case 15 --------------------------------------");
                    for (String po : accumulateQuotaMap15.keySet()) {
                        System.out.println("PO = " + po);
                        for (Map.Entry<String, PpsrProductCsElementDto> entry : accumulateQuotaMap15.get(po).entrySet()) {
                            PpsrProductCsElementDto productCS = entry.getValue();
                            System.out.println("Quota Type = " + entry.getKey() + " offer ID =" + productCS.getId()
                                    + " DA ID=" + productCS.getPpsrProductCsElementDto().getId() + " Value=" + productCS.getPpsrProductCsElementDto().getValue());
                        }

                    }
                    break;
                //Default case statement
                default:
                    System.out.println("Not use =" + number);
            }
        }
    }


    public static Map<String, Map<String, PpsrProductCsElementDto>> accumulateRemainingQuotaBaseUponRolloverMappingInfoTabl_1(final Map<String,
            Map<String, PpsrProductCsElementDto>> sourceQuotaMap, final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap,
            final List<PpsrProductRolloverRulesetMappingDto> rolloverMappingList,String scenario) {
        Map<String, Map<String, PpsrProductCsElementDto>> targetQuotafinalMap = new LinkedHashMap<>();
        for (String targetPO : targetQuotaMap.keySet()) {
            if (MapUtils.isNotEmpty(targetQuotaMap.get(targetPO))) {
                final List<PpsrProductRolloverRulesetMappingDto> matchRolover = rolloverMappingList.stream().filter(r -> r.getRollover_po().equalsIgnoreCase(targetPO)).collect(Collectors.toList());
                final boolean matchScanario = matchRolover.stream().anyMatch(r -> Arrays.stream(r.getScenario().split(";")).anyMatch(s ->
                        (scenario.toLowerCase()).contains(s.toLowerCase().trim())));
                if (!matchRolover.isEmpty() && matchScanario) {
                    Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                    for (String targetQuotaType : targetQuotas.keySet()) {
                        String sourcekeyMap = null;
                        if (matchRolover.get(0).getAttributeName().toLowerCase().contains(targetQuotaType.toLowerCase())) {
                            for (Map.Entry<String, Map<String, PpsrProductCsElementDto>> entry : sourceQuotaMap.entrySet()) {

                                Map<String, PpsrProductCsElementDto> innerMap = entry.getValue();
                              System.out.println("Outer Key: " + sourcekeyMap);
                                for (Map.Entry<String, PpsrProductCsElementDto> innerEntry : innerMap.entrySet()) {
                                    String sourceQuotaType = innerEntry.getKey();
                                    if (targetQuotaType.equalsIgnoreCase(sourceQuotaType)) {
                                        sourcekeyMap = entry.getKey();
                                        PpsrProductCsElementDto targetQuota = targetQuotas.get(targetQuotaType);

                                        PpsrProductCsElementDto csElementDto = innerEntry.getValue();
                                        //targetQuota.setStartDate(csElementDto.getStartDate());
                                        //targetQuota.setExpiryDate(csElementDto.getExpiryDate());
                                        Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + Long.valueOf(csElementDto.getPpsrProductCsElementDto().getValue());
                                        targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());

                                    }
                                }
                            }
                        }
                        if(sourcekeyMap != null){
                            sourceQuotaMap.remove(sourcekeyMap);
                        }

                    }
                }

            }
        }
        addSourceQuotaIntoTarget(targetQuotaMap,sourceQuotaMap);
        return targetQuotaMap;
    }

    private static void addSourceQuotaIntoTarget(Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap, Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap) {
        if (sourceQuotaMap != null && !sourceQuotaMap.isEmpty()) {
            for (Map.Entry<String, Map<String, PpsrProductCsElementDto>> sourceEntry : sourceQuotaMap.entrySet()) {
                String sourceKey = sourceEntry.getKey();
                Map<String, PpsrProductCsElementDto> sourceInnerMap = sourceEntry.getValue();
                targetQuotaMap.put(sourceKey, new HashMap<>(sourceInnerMap));
                /*
                // Check if targetQuotaMap already contains the sourceKey
                if (targetQuotaMap.containsKey(sourceKey)) {
                    // If it contains, merge the inner maps
                    targetQuotaMap.get(sourceKey).putAll(sourceInnerMap);
                } else {
                    // If it doesn't contain, add the entire entry
                    targetQuotaMap.put(sourceKey, new HashMap<>(sourceInnerMap));
                }*/
            }
        }
    }


    // new method
    public static Map<String, Map<String, PpsrProductCsElementDto>> accumulateRemainingQuotaBaseUponRolloverMappingInfoTable(final Map<String,
            Map<String, PpsrProductCsElementDto>> sourceQuotaMap, final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap,
             final List<PpsrProductRolloverRulesetMappingDto> rolloverMappingList,String scenario) {
       // String rolloverScenario = fdpRequest.getCircle().getConfigurationKeyValueMap().get(ConfigurationKey.ROLLOVER_SCENARIO_INFO_TABLE.getAttributeName());
       // String scenario = fdpRequest.getRequestMapParam(PpsrConstants.SCENARIO).getValue().toString() + PpsrConstants.UNDERSCORE +
          //      fdpRequest.getRequestMapParam(PpsrConstants.SUBSCENARIO).getValue().toString();

        List<String> targetquotaKey = null;
        Map<String, Map<String, PpsrProductCsElementDto>> accmulatedSourceQuotaKey =  new LinkedHashMap<>();
        Map<String, PpsrProductCsElementDto> mapOfNotAccoumatedSourcePO = null;
        final Map<String, Map<String, PpsrProductCsElementDto>> sourceNotAccoumatedQuotaMap = new LinkedHashMap<>();
        try {
            // Loop through each target PO
            List<String> rolloverQuotaType = new ArrayList<>();
            for (String targetPO : targetQuotaMap.keySet()) {
                if (MapUtils.isNotEmpty(targetQuotaMap.get(targetPO))) {
                    String tempSourePO = null;
                    targetquotaKey = new ArrayList<>();
                    final List<PpsrProductRolloverRulesetMappingDto> matchRolover = rolloverMappingList.stream().filter(r -> r.getRollover_po().equalsIgnoreCase(targetPO)).collect(Collectors.toList());
                    if (!matchRolover.isEmpty() && matchRolover.stream().anyMatch(r -> Arrays.stream(r.getScenario().split(";")).anyMatch(s ->
                            (scenario.toLowerCase()).contains(s.toLowerCase().trim())))) {
                        Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                        int sourcePOCounter = 1;
                        for (String sourcePO : sourceQuotaMap.keySet()) {
                            if (MapUtils.isNotEmpty(sourceQuotaMap.get(sourcePO))) {
                                mapOfNotAccoumatedSourcePO = new LinkedHashMap<>();

                                if (skipAccumulations(sourceQuotaMap.get(sourcePO), targetquotaKey)) {
                                    Map<String, PpsrProductCsElementDto> sourceQuotas = sourceQuotaMap.get(sourcePO);
                                    for (String targetQuotaType : targetQuotas.keySet()) {
                                        for (String sourceQuotaType : sourceQuotas.keySet()) {
                                            if (matchRolover.get(0).getAttributeName().toLowerCase().contains(targetQuotaType.toLowerCase()) || rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(sourceQuotaType))) {

                                                if (targetQuotaType.equalsIgnoreCase(sourceQuotaType)) {
                                                    PpsrProductCsElementDto targetQuota = targetQuotas.get(targetQuotaType);

                                                    PpsrProductCsElementDto csElementDto = sourceQuotas.get(sourceQuotaType);
                                                    targetQuota.setStartDate(csElementDto.getStartDate());
                                                    targetQuota.setExpiryDate(csElementDto.getExpiryDate());
                                                    Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + Long.valueOf(csElementDto.getPpsrProductCsElementDto().getValue());
                                                    targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                                    targetquotaKey.add(targetQuotaType);
                                                    Map<String, PpsrProductCsElementDto> usedSourcePO = new LinkedHashMap<>();
                                                    usedSourcePO.put(sourceQuotaType, sourceQuotas.get(sourceQuotaType));
                                                    accmulatedSourceQuotaKey.put(sourcePO, usedSourcePO);
                                                    sourceQuotas.computeIfPresent(sourceQuotaType, (k, v) -> {
                                                        v.getPpsrProductCsElementDto().setValue("0");
                                                        return v;
                                                    });
                                                    tempSourePO = sourcePO;
                                                    rolloverQuotaType.add(targetQuotaType);
                                                    //break;
                                                } else {
                                                    if (sourcePOCounter == 1) {
                                                        mapOfNotAccoumatedSourcePO.put(sourceQuotaType, sourceQuotas.get(sourceQuotaType));
                                                        /*PpsrProductCsElementDto csElementDto = sourceQuotas.get(sourceQuotaType);
                                                        mapOfNotAccoumatedSourcePO.put(sourceQuotaType, Long.valueOf(csElementDto.getPpsrProductCsElementDto().getValue()));*/
                                                    }
                                                }

                                            }
                                        }
                                    }
                                }

                                //sourceQuotaMap.remove(sourcePO);
                                targetquotaKey.forEach(mapOfNotAccoumatedSourcePO::remove);
                                if (!mapOfNotAccoumatedSourcePO.isEmpty())
                                    sourceNotAccoumatedQuotaMap.put(sourcePO, mapOfNotAccoumatedSourcePO);
                                sourcePOCounter++;
                            }
                        }
                        if (null != tempSourePO) sourceQuotaMap.remove(tempSourePO);
                    }

                }
            }
            if (MapUtils.isNotEmpty(accmulatedSourceQuotaKey) && MapUtils.isNotEmpty(sourceNotAccoumatedQuotaMap)) {
                List<String> keysToRemove = new ArrayList<>();
                accmulatedSourceQuotaKey.keySet().forEach(key -> {
                    sourceNotAccoumatedQuotaMap.keySet().forEach(accKey -> {
                        if (key.equalsIgnoreCase(accKey)) {
                            Map<String, PpsrProductCsElementDto> sourceQuotas = accmulatedSourceQuotaKey.get(accKey);
                            Map<String, PpsrProductCsElementDto> accQuotas = sourceNotAccoumatedQuotaMap.get(key);
                            sourceQuotas.keySet().forEach(sourceQuotasKey -> {
                                accQuotas.keySet().forEach(accQuotasKey -> {
                                    if (sourceQuotasKey.equalsIgnoreCase(accQuotasKey)
                                            && sourceQuotas.get(sourceQuotasKey).getPpsrProductCsElementDto().getValue().equals(accQuotas.get(accQuotasKey).getPpsrProductCsElementDto().getValue())) {
                                        keysToRemove.add(key);
                                    }
                                });
                            });
                        }
                    });
                });
            }
            if (null != sourceNotAccoumatedQuotaMap && !sourceNotAccoumatedQuotaMap.isEmpty()) {
                for (String targetPO : targetQuotaMap.keySet()) {
                    if (MapUtils.isNotEmpty(targetQuotaMap.get(targetPO))) {
                        for (String accPO : sourceNotAccoumatedQuotaMap.keySet()) {
                            if (MapUtils.isNotEmpty(sourceNotAccoumatedQuotaMap.get(accPO))) {
                                Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                                Map<String, PpsrProductCsElementDto> accQuotas = sourceNotAccoumatedQuotaMap.get(accPO);
                                for (String targetQuotaType : targetQuotas.keySet()) {
                                    for (String accQuotaType : accQuotas.keySet()) {
                                        if (targetQuotaType.equalsIgnoreCase(accQuotaType) && rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(accQuotaType))) {
                                            PpsrProductCsElementDto targetQuota = targetQuotas.get(targetQuotaType);
                                            PpsrProductCsElementDto sourceQuota = accQuotas.get(accQuotaType);
                                            Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + Long.valueOf(sourceQuota.getPpsrProductCsElementDto().getValue());
                                            targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            //System.out.println("Error in accumulateRemainingQuotaBaseUponRolloverMappingInfoTable:: {}, request id : {}", ExceptionUtils.getStackTrace(e), fdpRequest.getRequestId());
        }
        return targetQuotaMap;
    }
    private static boolean skipAccumulations(Map<String, PpsrProductCsElementDto> quotaMap, List<String> targetquotaKey) {
        return !targetquotaKey.stream().anyMatch(quotaMap::containsKey);
    }

    // Method to accumulate quotas from the target PO and source PO
    public static Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotas(
            final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap,
            final Map<String, Map<String, Long>> sourceQuotaMap, List<PpsrProductRolloverRulesetMappingDto> rolloverMapping) {

        List<String> targetquotaKey = null;
        Map<String, Map<String, Long>> accmulatedSourceQuotaKey =  new LinkedHashMap<>();
        Map<String, Long> mapOfNotAccoumatedSourcePO = null;
        final Map<String, Map<String, Long>> sourceNotAccoumatedQuotaMap = new LinkedHashMap<>();

        // Loop through each target PO
        List<String> rolloverQuotaType = new ArrayList<>();
        for (String targetPO : targetQuotaMap.keySet()) {
            String tempSourePO = null;
            targetquotaKey = new ArrayList<>();
            final List<PpsrProductRolloverRulesetMappingDto> matchRolover = rolloverMapping.stream().filter(r -> r.getRollover_po().equalsIgnoreCase(targetPO)).collect(Collectors.toList());
            if (!matchRolover.isEmpty()) {
                Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                int sourcePOCounter = 1;
                for (String sourcePO : sourceQuotaMap.keySet()) {
                    mapOfNotAccoumatedSourcePO = new LinkedHashMap<>();

                    if (skipAccumulation(sourceQuotaMap.get(sourcePO), targetquotaKey)) {
                        Map<String, Long> sourceQuotas = sourceQuotaMap.get(sourcePO);
                        for (String targetQuotaType : targetQuotas.keySet()) {
                            for (String sourceQuotaType : sourceQuotas.keySet()) {
                                if (matchRolover.get(0).getAttributeName().contains(targetQuotaType) || rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(sourceQuotaType))) {

                                    if (targetQuotaType.equalsIgnoreCase(sourceQuotaType)) {
                                        PpsrProductCsElementDto targetQuota = targetQuotas.get(targetQuotaType);
                                        Long sourceQuota = sourceQuotas.get(sourceQuotaType);
                                        Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceQuota;
                                        targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                        targetquotaKey.add(targetQuotaType);
                                        Map<String, Long> usedSourcePO = new LinkedHashMap<>();
                                        usedSourcePO.put(sourceQuotaType, sourceQuotas.get(sourceQuotaType));
                                        accmulatedSourceQuotaKey.put(sourcePO, usedSourcePO);
                                        sourceQuotas.computeIfPresent(sourceQuotaType,(k, v) -> 0l);
                                        tempSourePO = sourcePO;
                                        rolloverQuotaType.add(targetQuotaType);
                                        //break;
                                    } else {
                                        if (sourcePOCounter == 1) {
                                            mapOfNotAccoumatedSourcePO.put(sourceQuotaType, sourceQuotas.get(sourceQuotaType));
                                           // mapOfNotAccoumatedSourcePO.putAll(sourceQuotas);
                                        }
                                    }

                                }
                            }
                        }
                    }

                    //sourceQuotaMap.remove(sourcePO);
                    targetquotaKey.forEach(mapOfNotAccoumatedSourcePO::remove);
                    if (!mapOfNotAccoumatedSourcePO.isEmpty())
                        sourceNotAccoumatedQuotaMap.put(sourcePO, mapOfNotAccoumatedSourcePO);
                    sourcePOCounter++;
                }
                if (null != tempSourePO)
                    sourceQuotaMap.remove(tempSourePO);
            }

        }
        /*for (String key : accmulatedSourceQuotaKey.keySet()) {
            for(String accKey: sourceNotAccoumatedQuotaMap.keySet()){
                if(key.equalsIgnoreCase(accKey)){
                    Map<String, Long> sourceQuotas = accmulatedSourceQuotaKey.get(accKey);
                    Map<String, Long> accQuotas = sourceNotAccoumatedQuotaMap.get(key);
                    for (String sourceQuotasKey : sourceQuotas.keySet()) {
                        for (String accQuotasKey : accQuotas.keySet()) {
                            if(sourceQuotasKey.equalsIgnoreCase(accQuotasKey) && sourceQuotas.get(sourceQuotasKey).equals(accQuotas.get(accQuotasKey))){
                                sourceNotAccoumatedQuotaMap.remove(key);
                            }
                        }

                    }
                }

            }

        }*/
        List<String> keysToRemove = new ArrayList<>();
        accmulatedSourceQuotaKey.keySet().forEach(key -> {
            sourceNotAccoumatedQuotaMap.keySet().forEach(accKey -> {
                if (key.equalsIgnoreCase(accKey)) {
                    Map<String, Long> sourceQuotas = accmulatedSourceQuotaKey.get(accKey);
                    Map<String, Long> accQuotas = sourceNotAccoumatedQuotaMap.get(key);
                    sourceQuotas.keySet().forEach(sourceQuotasKey -> {
                        accQuotas.keySet().forEach(accQuotasKey -> {
                            if (sourceQuotasKey.equalsIgnoreCase(accQuotasKey) && sourceQuotas.get(sourceQuotasKey).equals(accQuotas.get(accQuotasKey))) {
                                keysToRemove.add(key);
                            }
                        });
                    });
                }
            });
        });
        keysToRemove.forEach(sourceNotAccoumatedQuotaMap::remove);
        if (null != sourceNotAccoumatedQuotaMap && !sourceNotAccoumatedQuotaMap.isEmpty()) {
            for (String targetPO : targetQuotaMap.keySet()) {
                for (String accPO : sourceNotAccoumatedQuotaMap.keySet()) {
                    Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                    Map<String, Long> accQuotas = sourceNotAccoumatedQuotaMap.get(accPO);
                    for (String targetQuotaType : targetQuotas.keySet()) {
                        for (String accQuotaType : accQuotas.keySet()) {
                            if (targetQuotaType.equalsIgnoreCase(accQuotaType) && rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(accQuotaType))) {
                                PpsrProductCsElementDto targetQuota = targetQuotas.get(targetQuotaType);
                                Long sourceQuota = accQuotas.get(accQuotaType);
                                Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceQuota;
                                targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                            }
                        }
                    }
                }
            }
        }

        return targetQuotaMap;
    }
    //accumulateQuotasUsingJava8
    public static Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotasUsingJava8(
            final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap,
            final Map<String, Map<String, Long>> sourceQuotaMap,List<PpsrProductRolloverRulesetMappingDto> rolloverMapping) {
        //List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = getRolloverMapping();
        Map<String, Map<String, Long>> sourceNotAccumulatedQuotaMap = new LinkedHashMap<>();
        List<String> rolloverQuotaType = new ArrayList<>();

        targetQuotaMap.forEach((targetPO, targetQuotas) -> {
            List<String> targetQuotaKeys = new ArrayList<>();
            List<PpsrProductRolloverRulesetMappingDto> matchRollover = rolloverMapping.stream()
                    .filter(r -> r.getRollover_po().equalsIgnoreCase(targetPO))
                    .collect(Collectors.toList());

            if (!matchRollover.isEmpty()) {
                AtomicInteger sourcePOCounter = new AtomicInteger(1);
                sourceQuotaMap.entrySet().stream()
                        .filter(entry -> !skipAccumulation(entry.getValue(), targetQuotaKeys))
                        .forEach(entry -> {
                            String sourcePO = entry.getKey();
                            Map<String, Long> sourceQuotas = entry.getValue();
                            Map<String, Long> notAccumulatedSourcePO = new LinkedHashMap<>();

                            targetQuotas.forEach((targetQuotaType, targetQuota) -> {
                                sourceQuotas.forEach((sourceQuotaType, sourceQuota) -> {
                                    boolean shouldAccumulateQuota = matchRollover.get(0).getAttributeName().contains(targetQuotaType)
                                            || rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(sourceQuotaType));

                                    if (shouldAccumulateQuota && targetQuotaType.equalsIgnoreCase(sourceQuotaType)) {
                                        Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceQuota;
                                        targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                        targetQuotaKeys.add(targetQuotaType);
                                        sourceQuotas.put(sourceQuotaType, 0L);
                                        rolloverQuotaType.add(targetQuotaType);
                                    } else if (sourcePOCounter.get() == 1) {
                                        notAccumulatedSourcePO.put(sourceQuotaType, sourceQuotas.get(sourceQuotaType));
                                    }
                                });
                            });

                            targetQuotaKeys.forEach(notAccumulatedSourcePO::remove);

                            if (!notAccumulatedSourcePO.isEmpty()) {
                                sourceNotAccumulatedQuotaMap.put(sourcePO, notAccumulatedSourcePO);
                            }

                            sourcePOCounter.incrementAndGet();
                        });
            }
        });

        if (!sourceNotAccumulatedQuotaMap.isEmpty()) {
            targetQuotaMap.forEach((targetPO, targetQuotas) -> {
                sourceNotAccumulatedQuotaMap.forEach((accPO, accQuotas) -> {
                    targetQuotas.forEach((targetQuotaType, targetQuota) -> {
                        accQuotas.entrySet().stream()
                                .filter(entry -> targetQuotaType.equalsIgnoreCase(entry.getKey()) && rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(entry.getKey())))
                                .forEach(entry -> {
                                    Long sourceQuota = entry.getValue();
                                    Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceQuota;
                                    targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                });
                    });
                });
            });
        }

        return targetQuotaMap;
    }

    public static Map<String, Map<String, PpsrProductCsElementDto>> accumulateQuotasUsingJava8_opt(
            final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap,
            final Map<String, Map<String, Long>> sourceQuotaMap,List<PpsrProductRolloverRulesetMappingDto> rolloverMapping) {
        //List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = getRolloverMapping();
        Map<String, Map<String, Long>> sourceNotAccumulatedQuotaMap = new LinkedHashMap<>();
        List<String> rolloverQuotaType = new ArrayList<>();

        targetQuotaMap.forEach((targetPO, targetQuotas) -> {
            List<String> targetQuotaKeys = new ArrayList<>();
            Optional<List<PpsrProductRolloverRulesetMappingDto>> matchRollover = Optional.of(rolloverMapping.stream()
                    .filter(r -> r.getRollover_po().equalsIgnoreCase(targetPO))
                    .collect(Collectors.toList()));

            matchRollover.ifPresent(rollover -> {
                sourceQuotaMap.entrySet().stream()
                        .filter(entry -> !skipAccumulation(entry.getValue(), targetQuotaKeys))
                        .forEach(entry -> {
                            String sourcePO = entry.getKey();
                            Map<String, Long> sourceQuotas = entry.getValue();
                            Map<String, Long> notAccumulatedSourcePO = new LinkedHashMap<>();

                            targetQuotas.forEach((targetQuotaType, targetQuota) -> {
                                sourceQuotas.entrySet().stream()
                                        .filter(sourceEntry -> rollover.get(0).getAttributeName().contains(targetQuotaType)
                                                || rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(sourceEntry.getKey())))
                                        .filter(sourceEntry -> targetQuotaType.equalsIgnoreCase(sourceEntry.getKey()))
                                        .forEach(sourceEntry -> {
                                            Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceEntry.getValue();
                                            targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                            targetQuotaKeys.add(targetQuotaType);
                                            sourceQuotas.put(sourceEntry.getKey(), 0L);
                                            rolloverQuotaType.add(targetQuotaType);
                                        });

                                if (notAccumulatedSourcePO.isEmpty()) {
                                    notAccumulatedSourcePO.putAll(sourceQuotas);
                                }
                            });

                            targetQuotaKeys.forEach(notAccumulatedSourcePO::remove);

                            if (!notAccumulatedSourcePO.isEmpty()) {
                                sourceNotAccumulatedQuotaMap.put(sourcePO, notAccumulatedSourcePO);
                            }
                        });
            });
        });

        if (!sourceNotAccumulatedQuotaMap.isEmpty()) {
            targetQuotaMap.forEach((targetPO, targetQuotas) -> {
                sourceNotAccumulatedQuotaMap.forEach((accPO, accQuotas) -> {
                    targetQuotas.forEach((targetQuotaType, targetQuota) -> {
                        accQuotas.entrySet().stream()
                                .filter(entry -> targetQuotaType.equalsIgnoreCase(entry.getKey()) && rolloverQuotaType.stream().anyMatch(t -> t.equalsIgnoreCase(entry.getKey())))
                                .forEach(entry -> {
                                    Long sourceQuota = entry.getValue();
                                    Long accumulatedQuota = Long.valueOf(targetQuota.getPpsrProductCsElementDto().getValue()) + sourceQuota;
                                    targetQuota.getPpsrProductCsElementDto().setValue(accumulatedQuota.toString());
                                });
                    });
                });
            });
        }

        return targetQuotaMap;
    }


    private static boolean skipAccumulation(Map<String, Long> quotaMap, List<String> targetquotaKey) {
        return !targetquotaKey.stream().anyMatch(quotaMap::containsKey);
    }

//accumulateQuotasUsingJava8


    //private static boolean

    public static List<PpsrProductRolloverRulesetMappingDto> getNormalRolloverMapping() {
      List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = new ArrayList<>();
      /*rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(5l, "PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_FDM_UNLIM_15GB_30D:MRFDU0002Y20000001", "Rebuy_Upgrade; Renewal", "DataMainQuota|NightQuota"));
      rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(6l, "PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_COM_ROM_MID_EST_5GB_4D", "PO_ADO_FDM_UNLIM_15GB_30D:MRFDU0002Y20000001", "Rebuy_Upgrade; Renewal", "NightQuota"));*/
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_FDM_UNLIM_15GB_30D:MRFDU0002Y20000001", "Rebuy_Upgrade; Renewal", "DataMainQuota|NightQuota|LocalQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_COM_ROM_MID_EST_5GB_4D", "PO_ADO_FDM_UNLIM_15GB_30D:MRFDU0002Y20000001", "Rebuy_Upgrade; Renewal", "LocalQuota|NightQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_COM_ROM_MID_EST_5GB_11D", "PO_ADO_COM_ROM_MID_EST_5GB_5D", "PO_ADO_FDM_UNLIM_15GB_30D:MRFDU0002Y20000001", "Rebuy_Upgrade; Renewal", "LocalQuota|NightQuota"));




        return rolloverMapping;

    }

    public static List<PpsrProductRolloverRulesetMappingDto> getALLCVMRolloverMapping() {
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = new ArrayList<>();
          rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(1l,"PO_ADO_CVM", "PO_ADO_CVM_4GQUOTA", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "4GQUOTA"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(2l,"PO_ADO_CVM", "PO_ADO_CVM_AppQuota", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "AppQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(3l,"PO_ADO_CVM", "PO_ADO_CVM_Data", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "Data"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(4l,"PO_ADO_CVM", "PO_ADO_CVM_DataBonusQuota", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "DataBonusQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(4l,"PO_ADO_CVM", "PO_ADO_CVM_DataLocalQuota", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "DataLocalQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(5l,"PO_ADO_CVM", "PO_ADO_CVM_DataMainQuota", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "DataMainQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(7l,"PO_ADO_CVM", "PO_ADO_CVM_DataNightQuota", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "DataNightQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(8l,"PO_ADO_CVM", "PO_ADO_CVM_FlatCall", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "FlatCall"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(9l,"PO_ADO_CVM", "PO_ADO_CVM_PulsaMoney", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "PulsaMoney"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(10l,"PO_ADO_CVM", "PO_ADO_CVM_SMSAllnet", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "SMSAllnet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(11l,"PO_ADO_CVM", "PO_ADO_CVM_SMSOnNet", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "SMSOnNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(12l,"PO_ADO_CVM", "PO_ADO_CVM_VoiceAllNet", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "VoiceAllNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(13l,"PO_ADO_CVM", "PO_ADO_CVM_VoiceOffNet", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "VoiceOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(14l,"PO_ADO_CVM", "PO_ADO_CVM_VoiceOnNet", "PO_ADO_CVM:MRCVM00060000000275", "Rebuy_Upgrade; Renewal", "VoiceOnNet"));


        return rolloverMapping;

    }

    public static List<PpsrProductRolloverRulesetMappingDto> getUsercase13CVMRolloverMapping() {
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = new ArrayList<>();
        /// for usecase 13
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_MAINQUOTA", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "DataMainQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_NIGHTQUOTA", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "DataNightQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ALLNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSAllnet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_OFFNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ONNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSOnNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ALLNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceAllNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_OFFNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ONNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceOnNet"));

        return rolloverMapping;

    }

    public static List<PpsrProductRolloverRulesetMappingDto> getUsercase14CVMRolloverMapping() {
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = new ArrayList<>();
        /// for usecase 13
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_MAINQUOTA", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "DataMainQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_NIGHTQUOTA", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "DataNightQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ALLNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSAllnet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_OFFNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ONNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "SMSOnNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ALLNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceAllNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_OFFNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ONNET", "PO_ADO_CVM_FIW:MRCVM0007000000001", "Rebuy_Upgrade; Renewal", "VoiceOnNet"));

        return rolloverMapping;

    }
    public static List<PpsrProductRolloverRulesetMappingDto> getUsercase15CVMRolloverMapping() {
        List<PpsrProductRolloverRulesetMappingDto> rolloverMapping = new ArrayList<>();
        /// for usecase 13
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_DATABONUS", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "DATABONUS"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_MAINQUOTA_NOTIF", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "DataMainQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_NIGHTQUOTA", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "DataNightQuota"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ALLNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "SMSAllNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(16l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_OFFNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "SMSOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(17l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_SMS_ONNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "SMSOnNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ALLNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "VoiceAllNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_OFFNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "VoiceOffNet"));
        rolloverMapping.add(new PpsrProductRolloverRulesetMappingDto(15l,"PO_ADO_CVM_FIW", "PO_ADO_CVM_VOICE_ONNET", "PO_ADO_CVM_FIM:MRCVM0006000000001", "Rebuy_Upgrade; Renewal", "VoiceOnNet"));

        return rolloverMapping;

    }
    public static void addMissingQuotaInSourceToTarget(final List<Offer> offers, final Map<String, Map<String, PpsrProductCsElementDto>> sourceQuotaMap, final Map<String, Map<String, PpsrProductCsElementDto>> targetQuotaMap, final List<PpsrProductRolloverRulesetMappingDto> rolloverMappingList/*, final FDPRequest fdpRequest, final Logger circleLogger*/) {
      //  circleLogger.info("Enter into addMissingQuotaInSourceToTarget() method request id : {}", fdpRequest.getRequestId());
        try {
            // List<String> rolloverQuotaType = new ArrayList<>();
            if (null != sourceQuotaMap && !sourceQuotaMap.isEmpty()) {
                for (String sourcePO : sourceQuotaMap.keySet()) {
                    final List<PpsrProductRolloverRulesetMappingDto> matchRolover = rolloverMappingList.stream().filter(r -> r.getRollover_po().equalsIgnoreCase(sourcePO)).collect(Collectors.toList());
                    if (!matchRolover.isEmpty() && MapUtils.isNotEmpty(targetQuotaMap.get(sourcePO))) {
                        for (String targetPO : targetQuotaMap.keySet()) {
                            if (MapUtils.isNotEmpty(targetQuotaMap.get(targetPO))) {
                                Map<String, PpsrProductCsElementDto> targetQuotas = targetQuotaMap.get(targetPO);
                                Map<String, PpsrProductCsElementDto> sourceQuotas = sourceQuotaMap.get(sourcePO);
                                // for (String targetQuotaType : targetQuotas.keySet()) {
                                for (String sourceQuotaType : sourceQuotas.keySet()) {
                                    if (matchRolover.get(0).getAttributeName().contains(sourceQuotaType)
                                            && !matchRolover.get(0).getAttributeName().contains(sourceQuotaType)
                                            && targetQuotas.keySet().stream().noneMatch(key -> key.equalsIgnoreCase(sourceQuotaType))                                                ) {
                                        PpsrProductCsElementDto sourceCSElementDto = sourceQuotas.get(sourceQuotaType);
                                        Offer offer = new Offer();
                                        offer.setOfferId(sourceCSElementDto.getId());
                                        offer.setStartDateTime(sourceCSElementDto.getStartDate());
                                        offer.setExpiryDateTime(sourceCSElementDto.getExpiryDate());
                                        DedicatedAccount dedicatedAccount = new DedicatedAccount();
                                        dedicatedAccount.setDedicatedAccountID(sourceCSElementDto.getPpsrProductCsElementDto().getId());
                                        dedicatedAccount.setDedicatedAccountValue1(sourceCSElementDto.getPpsrProductCsElementDto().getValue());
                                        offers.add(offer);
                                        Map<String, PpsrProductCsElementDto> offerDaMap = new LinkedHashMap<>();
                                        sourceCSElementDto.getPpsrProductCsElementDto().setValue("0");
                                        offerDaMap.put(sourceQuotaType,sourceCSElementDto);
                                        targetQuotaMap.put(sourcePO, offerDaMap);
                                       /* circleLogger.info(" Add missing Source Quota to Target Map using MissingQuotaInSourceToTarget() method SourcePO::{}, SourceQuotaType::{}, " +
                                                        " OfferId::{}, DaId::{}, AcutalSourceQuotaValue::{}, request id : {}",sourcePO,sourceQuotaType,sourceCSElementDto.getId(),
                                                sourceCSElementDto.getPpsrProductCsElementDto().getId(), sourceCSElementDto.getPpsrProductCsElementDto().getValue(), fdpRequest.getRequestId());*/

                                    }
                                }
                                //}
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            //circleLogger.error("Error in addMissingQuotaInSourceToTarget:: {}, request id : {}", ExceptionUtils.getStackTrace(e), fdpRequest.getRequestId());
        }
        // return targetQuotaMap;
    }

    public static void addMissingQuotaInSourceToTarget(final List<PpsrProductRolloverRulesetMappingDto> rolloverMappingList, String quotaType) {
          if (rolloverMappingList.stream()
                .anyMatch(rollover -> Arrays.stream(rollover.getAttributeName().split("\\|"))
                        .anyMatch(name -> name.equalsIgnoreCase(quotaType)))) {
            System.out.println("----------Matched -  ------------------------"+quotaType);
        }

    }
}
