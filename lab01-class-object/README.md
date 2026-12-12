# Lab 01: Class, Object, Constructor & Method

## วัตถุประสงค์การเรียนรู้
1. เข้าใจความสัมพันธ์ระหว่าง **Class** (แม่แบบ) และ **Object** (วัตถุที่สร้างขึ้นจริง)
2. สร้าง **Constructor Overloading** และใช้งาน `this(...)` เพื่อลดการเขียนโค้ดซ้ำซ้อน (Constructor Chaining)
3. เขียนเมธอดสำหรับคำนวณ (`calculateSubtotal`) และแสดงผลในรูปแบบตาราง (`displayInfo`)

---

## โครงสร้างไฟล์ในบทนี้

- `src/MenuItem.java` — คลาสตัวแทนรายการสินค้าในร้านกาแฟ ประกอบด้วย:
  - ฟิลด์ระดับ package-private: `itemId`, `name`, `category`, `price`, `quantity`
  - Constructor 3 แบบ (Overloaded):
    1. `MenuItem()` — กำหนดค่าเริ่มต้น `("M000", "Unknown Item", "General", 0.0, 1)`
    2. `MenuItem(String itemId, String name, double price)` — เรียกต่อไปยัง Constructor 5 พารามิเตอร์ด้วย `this(...)` โดยกำหนดหมวดหมู่เป็น `"Beverage"` และจำนวน `1`
    3. `MenuItem(String itemId, String name, String category, double price, int quantity)` — กำหนดค่าครบทุกฟิลด์
  - เมธอด `calculateSubtotal()` และ `displayInfo()`
- `src/Main.java` — สร้างอ็อบเจกต์ `MenuItem` จำนวน 4 รายการเพื่อทดสอบ Constructor ครบทั้ง 3 แบบ แสดงใบเสร็จแบบจัดคอลัมน์ และคำนวณยอดรวมทั้งหมด (Grand Total)

---

## วิธีคอมไพล์และรันโปรแกรม

```powershell
javac -d out src/*.java
java -cp out Main
```

## ตัวอย่างผลลัพธ์ที่คาดหวัง

```text
========================================================================
                       COFFEE POS - RECEIPT (LAB 01)
========================================================================
ID     | Item Name            | Category   |     Price | Qty |  Subtotal
------------------------------------------------------------------------
M000   | Unknown Item         | General    |      0.00 |   1 |      0.00
B001   | Iced Americano       | Beverage   |     65.00 |   1 |     65.00
B002   | Caramel Macchiato    | Beverage   |     85.00 |   2 |    170.00
K001   | Butter Croissant     | Bakery     |     55.00 |   3 |    165.00
------------------------------------------------------------------------
GRAND TOTAL:                                                  400.00 THB
========================================================================
```

---

## ภาพหน้าจอการทำงาน (Screenshots)

### 1. ผลการคอมไพล์และรันโปรแกรม
![Lab 01 Compile and Run](./screenshots/01_compile_and_run.png)

### 2. โค้ด `MenuItem.java` (Overloaded Constructors & Methods)
![Lab 01 MenuItem Constructors](./screenshots/02_menuitem_constructors.png)

### 3. โค้ด `Main.java` (การสร้างอ็อบเจกต์และพิมพ์ใบเสร็จ)
![Lab 01 Main Receipt](./screenshots/03_main_receipt.png)
