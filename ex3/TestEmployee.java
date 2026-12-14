package example.ex3;

import java.util.ArrayList;

public class TestEmployee {

    public static void main(String[] args) {
        FullTimeEmployee e1 = new FullTimeEmployee("Ahmet", 101, 30000.0, 5000.0);
        FullTimeEmployee e2 = new FullTimeEmployee("Ayşe", 101, 28000.0, 4000.0);
        System.out.println("Are they equal?: " + e1.equals(e2));

        ArrayList<Employee> staff = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            if (Math.random() < 0.5) {//%50 ihtimalle full time employee eklendi
                staff.add(new FullTimeEmployee("Employee " + (i + 1), 100 + i, 3000.0, 4000.0));
                staff.add(new PartTimeEmployee("Employee: " + (i + 1), 100 + i, 10000.0, 30, 250.0));
            }
        }
        for (Employee e : staff) {
            System.out.println(e);
        }

        int c1 = 0;
        int c2 = 0;
        double totalTax = 0;

        for (Employee e : staff) {
            if (e instanceof FullTimeEmployee) {
                c1++;
            } else if (e instanceof PartTimeEmployee) {
                c2++;
            }
            totalTax += e.calculateTax();

        }

        System.out.println("Full-Time Count: " + c1);
        System.out.println("Part-Time Count: " + c2);
        System.out.println("Total Tax Paid: " + totalTax);

    }

}
