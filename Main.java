package ru.netology;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int earning = 0;
        int spending = 0;
        while (true) {
            System.out.println("Выберите операцию и введите её номер: ");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогооблажения");
            System.out.println("Для завершения программы наберите end");
            String input = scanner.nextLine();
            if (input.equals("end")) {
                System.out.println("Программа завершена!"); //добавить сумму налогов и тп.
                break;
            }
            String moneyStr;
            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода: ");
                    moneyStr = scanner.nextLine();
                    int moneyEarning = Integer.parseInt(moneyStr);
                    earning += moneyEarning;
                    break;
                case 2:
                    System.out.println("Введите сумму расходов: ");
                    moneyStr = scanner.nextLine();
                    int moneySpending = Integer.parseInt(moneyStr);
                    spending += moneySpending;
                    break;
                case 3:
                    int taxEarning = TaxationEarling.taxEarning(earning);
                    int taxationEarlingMinusSpending =
                            TaxationEarlingMinusSpending.taxationEarlingMinusSpending(earning, spending);

                    if (taxEarning > taxationEarlingMinusSpending) {
                        System.out.println("Рекомендуемая система налогооблажения: УСН доходы минус расходы");
                    } else if (taxEarning < taxationEarlingMinusSpending) {
                        System.out.println("Рекомендуемая система налогооблажения: УСН доходы");
                    } else {
                        System.out.println("Можете выбрать любую систему налогообложения");
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }
    }
}











