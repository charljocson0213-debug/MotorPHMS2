package org.motorph;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

/*
 MotorPH_ReadFromFile.java
 This program reads employee payroll data from a text file and computes
 government deductions and net pay.
*/

public class MotorPH_ReadFromFile {

    public static double computeSSS(double salary) {
        return salary * 0.045;
    }

    public static double computePhilHealth(double salary) {
        return salary * 0.025;
    }

    public static double computePagIBIG(double salary) {
        return salary * 0.02;
    }

    public static double computeIncomeTax(double salary) {
        return salary * 0.10;
    }

    public static double computeNetPay(double salary) {
        double sss = computeSSS(salary);
        double philhealth = computePhilHealth(salary);
        double pagibig = computePagIBIG(salary);
        double tax = computeIncomeTax(salary);
        return salary - (sss + philhealth + pagibig + tax);
    }

    public static void main(String[] args) {

        String filePath = "src/main/java/org/motorph/employee_data.txt";
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Error: employee_data.txt file not found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] data = line.split(",");

                    if (data.length < 2) {
                        System.out.println("Invalid record format: " + line);
                        continue;
                    }

                    String name = data[0].trim();
                    double salary = Double.parseDouble(data[1].trim());

                    if (salary <= 0) {
                        System.out.println("Invalid salary for employee: " + name);
                        continue;
                    }

                    double sss = computeSSS(salary);
                    double philhealth = computePhilHealth(salary);
                    double pagibig = computePagIBIG(salary);
                    double tax = computeIncomeTax(salary);
                    double netPay = computeNetPay(salary);

                    System.out.println("====================================");
                    System.out.println("Employee Name : " + name);
                    System.out.println("Gross Salary  : " + salary);
                    System.out.println("SSS           : " + sss);
                    System.out.println("PhilHealth    : " + philhealth);
                    System.out.println("Pag-IBIG      : " + pagibig);
                    System.out.println("Income Tax    : " + tax);
                    System.out.println("Net Pay       : " + netPay);
                    System.out.println("====================================\n");

                } catch (NumberFormatException e) {
                    System.out.println("Invalid salary value in record: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}