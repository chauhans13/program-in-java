package java8.stream;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class NumberFormat {
    private String productPrice;

    public static void main(String[] args) {
        String productPrice = "";
        NumberFormat test = new NumberFormat();

        //String rechargeAmount = productPrice.contains(".") ? productPrice.substring(productPrice.indexOf(".")).substring(1).length() > 2 ? productPrice :
        // test.usingStringFormat(Double.valueOf(productPrice)) : test.usingStringFormat(Double.valueOf(productPrice));

        // check Null condition before transfer logic
        String rechargeAmount = productPrice.contains(".") ? productPrice.substring(productPrice.indexOf(".")).substring(1).length() > 2 ? productPrice
                : test.usingDecimalFormat(Double.valueOf(productPrice),new DecimalFormat("0.00")) : test.usingDecimalFormat(Double.valueOf(productPrice),new DecimalFormat("0.00"));

        System.out.println();
        System.out.println("Recharge Amount is := " + rechargeAmount);
        //--------------- Using DecimalFormat ----------------------------//
        //double input = 3.128;
        //test.usingDecimalFormat(input,new DecimalFormat("#.##"));
        //--------------- Using String.format -------------------//
        //test.usingStringFormat(Double.valueOf(price));
        //--------------- Using BigDecimal -------------------//
        //test.usingBigDecimalFormat(input);

    }

    private String usingStringFormat(double input) {
        System.out.println("------- usingStringFormat ---------------------");
        System.out.println("Given Input : " + input);
        System.out.println("String Format : " + String.format("%.2f", input));
        System.out.format("simple Format : %.2f", input);
        return String.format("%.2f", input);
    }

    private String usingDecimalFormat(double input,DecimalFormat df2) {
        //DecimalFormat df2 = new DecimalFormat("0.00");
        System.out.println("------- UsingDecimalFormat ---------------------");
        System.out.println("Given Input : " + input);
        System.out.println(" Normal Format : " + df2.format(input));    //3.14

        // DecimalFormat, default is RoundingMode.HALF_EVEN
        df2.setRoundingMode(RoundingMode.DOWN);
        System.out.println("\nFormat Down : " + df2.format(input));  //3.14

        df2.setRoundingMode(RoundingMode.UP);
        System.out.println("Format Up : " + df2.format(input));    //3.15
        return df2.format(input);

    }

    private void usingBigDecimalFormat(double input) {
        System.out.println("------- usingBigDecimalFormat ---------------------");
        System.out.println("double : " + input);
        BigDecimal bd = new BigDecimal(input).setScale(2, RoundingMode.HALF_UP);
        double newInput = bd.doubleValue();
        System.out.println("double : " + newInput);
    }
}
