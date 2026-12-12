# Lab 03: Inheritance, `super` & Class Diagram

## วัตถุประสงค์การเรียนรู้
1. ออกแบบโครงสร้างการสืบทอดคุณสมบัติ (**Inheritance**) ด้วยคีย์เวิร์ด `extends` เพื่อลดการเขียนโค้ดซ้ำระหว่างสินค้าแต่ละประเภท
2. ใช้ `super(...)` เพื่อส่งต่อค่าเริ่มต้นไปยัง Constructor ของคลาสแม่ (`MenuItem`)
3. ใช้ `@Override` เพื่อปรับพฤติกรรมของเมธอด `calculateSubtotal()` และ `displayInfo()` ให้เหมาะกับคลาสลูกแต่ละประเภท
4. อ่านและเขียนแผนภาพคลาส (**UML Class Diagram**) แสดงความสัมพันธ์แบบ *IS-A*

---

## แผนภาพคลาส (UML Class Diagram)

```mermaid
classDiagram
    class MenuItem {
        -String itemId
        -String name
        -double basePrice
        -int quantity
        +MenuItem(String itemId, String name, double basePrice, int quantity)
        +getItemId() String
        +getName() String
        +getBasePrice() double
        +getQuantity() int
        +setBasePrice(double basePrice) void
        +setQuantity(int quantity) void
        +calculateSubtotal() double
        +displayInfo() void
    }

    class Beverage {
        -String size
        -boolean isIced
        +Beverage(String itemId, String name, double basePrice, int quantity, String size, boolean isIced)
        +getSize() String
        +isIced() boolean
        +calculateSubtotal() double
        +displayInfo() void
    }

    class Bakery {
        -boolean isWarmedUp
        +Bakery(String itemId, String name, double basePrice, int quantity, boolean isWarmedUp)
        +isWarmedUp() boolean
        +displayInfo() void
    }

    MenuItem <|-- Beverage
    MenuItem <|-- Bakery
```

---

## โครงสร้างไฟล์ในบทนี้

- `src/MenuItem.java` — คลาสแม่เก็บข้อมูลพื้นฐานของสินค้าทุกรายการ (`itemId`, `name`, `basePrice`, `quantity`)
- `src/Beverage.java` — สืบทอดจาก `MenuItem` เพิ่มฟิลด์ `size` (`"S"`, `"M"`, `"L"`) และ `isIced` พร้อม Override `calculateSubtotal()` เพื่อบวกเพิ่ม `+10.0` บาท/แก้ว สำหรับไซส์ `L` และ `+5.0` บาท/แก้ว สำหรับเครื่องดื่มเย็น
- `src/Bakery.java` — สืบทอดจาก `MenuItem` เพิ่มฟิลด์ `isWarmedUp` และ Override `displayInfo()` แสดงสถานะ `Warmed` หรือ `Room Temp`
- `src/Main.java` — สร้างตัวอย่างสินค้า `Beverage` และ `Bakery` แล้วพิมพ์สรุปรายการสั่งซื้อรวม

---

## วิธีคอมไพล์และรันโปรแกรม

```powershell
javac -d out src/*.java
java -cp out Main
```

---

## ภาพหน้าจอการทำงาน (Screenshots)

### 1. ผลการคอมไพล์และรันโปรแกรม (Order Summary รวม Beverage & Bakery)
![Lab 03 Compile and Run](./screenshots/01_compile_and_run.png)

### 2. โค้ด `Beverage.java` (`extends MenuItem`, `super(...)`, `@Override`)
![Lab 03 Beverage Inheritance](./screenshots/02_beverage_inheritance.png)

### 3. โค้ด `Bakery.java` (`extends MenuItem`, `super(...)`, `@Override`)
![Lab 03 Bakery Inheritance](./screenshots/03_bakery_inheritance.png)
