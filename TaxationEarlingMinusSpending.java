package ru.netology;

public class TaxationEarlingMinusSpending {
    public static int taxationEarlingMinusSpending(int earning, int spending) {
        int tax15 = (earning - spending) * 15 / 100;
        if (tax15 > 0) {
            return tax15;
        } else {
            return 0;
        }
    }


}
