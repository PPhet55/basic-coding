# flowchart.md

```mermaid
flowchart TD
    A([Start]) --> B[Input destination]
    B --> C[Input weight]
    C --> D[Input express service]
    D --> E[Input VIP status]
    E --> F{Destination?}

    F -->|Bangkok/Metro| G{Weight range}
    F -->|Upcountry| H{Weight range}

    G -->|<=1| G1[Cost = 40]
    G -->|<=3| G2[Cost = 60]
    G -->|<=5| G3[Cost = 80]
    G -->|>5| G4[Cost = 100]

    H -->|<=1| H1[Cost = 60]
    H -->|<=3| H2[Cost = 90]
    H -->|<=5| H3[Cost = 120]
    H -->|>5| H4[Cost = 150]

    G1 --> I
    G2 --> I
    G3 --> I
    G4 --> I
    H1 --> I
    H2 --> I
    H3 --> I
    H4 --> I

    I{Express?}
    I -->|Yes| J[Cost = Cost + 30]
    I -->|No| K
    J --> K

    K{VIP?}
    K -->|Yes| L[Cost = Cost * 0.8]
    K -->|No| M
    L --> M

    M[Display total cost]
    M --> N([End])
```

---

## Pseudo Code

```
START
INPUT destination
INPUT weight
INPUT express
INPUT vip

IF destination == Bangkok THEN
    IF weight <= 1 THEN cost = 40
    ELSE IF weight <= 3 THEN cost = 60
    ELSE IF weight <= 5 THEN cost = 80
    ELSE cost = 100
ELSE IF destination == Upcountry THEN
    IF weight <= 1 THEN cost = 60
    ELSE IF weight <= 3 THEN cost = 90
    ELSE IF weight <= 5 THEN cost = 120
    ELSE cost = 150
END IF

IF express == true THEN
    cost = cost + 30
END IF

IF vip == true THEN
    cost = cost * 0.8
END IF

DISPLAY cost
END
```

---

# README.md

โปรแกรม **ShippingCalculator.java** เป็นโปรแกรมสำหรับคำนวณค่าจัดส่งสินค้า โดยใช้ข้อมูลจากผู้ใช้และเงื่อนไขที่กำหนด

## ขั้นตอนการทำงานของโปรแกรม

1. เริ่มต้นโปรแกรมและสร้าง Scanner เพื่อรับค่าจากผู้ใช้
2. รับค่าปลายทางการจัดส่ง (กรุงเทพฯ/ปริมณฑล หรือ ต่างจังหวัด)
3. รับค่าน้ำหนักของสินค้า (กิโลกรัม)
4. รับค่าการเลือกบริการด่วน (Express)
5. รับสถานะการเป็นสมาชิก VIP
6. ตรวจสอบปลายทางที่เลือก
7. ตรวจสอบช่วงน้ำหนักและกำหนดค่าจัดส่งพื้นฐาน
8. หากเลือกบริการด่วน จะเพิ่มค่าบริการ 30 บาท
9. หากเป็นสมาชิก VIP จะลดค่าจัดส่ง 20%
10. แสดงผลค่าจัดส่งทั้งหมด
11. จบการทำงานของโปรแกรม

---

# ShippingCalculatorTh.java

```java
import java.util.Scanner;

public class ShippingCalculatorTh {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("เลือกปลายทาง (1 = กรุงเทพฯ/ปริมณฑล, 2 = ต่างจังหวัด): ");
        int destination = sc.nextInt();

        System.out.print("กรอกน้ำหนักสินค้า (กิโลกรัม): ");
        double weight = sc.nextDouble();

        System.out.print("เลือกบริการด่วน (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("เป็นสมาชิก VIP หรือไม่ (true/false): ");
        boolean vip = sc.nextBoolean();

        double cost = 0;

        if (destination == 1) {
            if (weight <= 1) cost = 40;
            else if (weight <= 3) cost = 60;
            else if (weight <= 5) cost = 80;
            else cost = 100;
        } else if (destination == 2) {
            if (weight <= 1) cost = 60;
            else if (weight <= 3) cost = 90;
            else if (weight <= 5) cost = 120;
            else cost = 150;
        } else {
            System.out.println("เลือกปลายทางไม่ถูกต้อง");
            return;
        }

        if (express) {
            cost += 30;
        }

        if (vip) {
            cost *= 0.8;
        }

        System.out.println("ค่าจัดส่งทั้งหมด = " + cost + " บาท");
        sc.close();
    }
}
```
