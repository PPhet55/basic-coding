import java.util.Scanner;

public class ShippingCalculatorTH {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("เลือกปลายทางการจัดส่ง (1 = กรุงเทพฯ/ปริมณฑล, 2 = ต่างจังหวัด): ");
        int destination = sc.nextInt();

        System.out.print("กรอกน้ำหนักสินค้า (กิโลกรัม): ");
        double weight = sc.nextDouble();

        System.out.print("เลือกบริการด่วน (true = ใช่, false = ไม่ใช่): ");
        boolean express = sc.nextBoolean();

        System.out.print("เป็นสมาชิก VIP หรือไม่ (true = ใช่, false = ไม่ใช่): ");
        boolean vip = sc.nextBoolean();

        double cost = 0;

        // คำนวณค่าจัดส่งพื้นฐาน
        if (destination == 1) { // กรุงเทพฯ และปริมณฑล
            if (weight <= 1)
                cost = 40;
            else if (weight <= 3)
                cost = 60;
            else if (weight <= 5)
                cost = 80;
            else
                cost = 100;
        } else if (destination == 2) { // ต่างจังหวัด
            if (weight <= 1)
                cost = 60;
            else if (weight <= 3)
                cost = 90;
            else if (weight <= 5)
                cost = 120;
            else
                cost = 150;
        } else {
            System.out.println("เลือกปลายทางไม่ถูกต้อง");
            sc.close();
            return;
        }

        // เพิ่มค่าบริการด่วน
        if (express) {
            cost += 30;
        }

        // ส่วนลดสมาชิก VIP 20%
        if (vip) {
            cost *= 0.8;
        }

        System.out.println("ค่าจัดส่งทั้งหมด = " + cost + " บาท");
        sc.close();
    }
}

