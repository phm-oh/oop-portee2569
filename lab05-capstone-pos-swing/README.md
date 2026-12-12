# Lab 05: OOP Capstone — Exception Handling, File I/O & Java Swing GUI

## วัตถุประสงค์การเรียนรู้
1. นำโครงสร้าง OOP จาก Lab 01–04 (`Discountable`, `MenuItem`, `Beverage`, `Bakery`) มาต่อยอดเป็นแอปพลิเคชัน **Coffee POS** แบบสมบูรณ์
2. สร้างและใช้งาน **Custom Checked Exception** (`InvalidOrderException`) เพื่อตรวจสอบความถูกต้องของข้อมูลจากผู้ใช้และจัดการข้อผิดพลาดผ่าน `JOptionPane`
3. บันทึกและอ่านข้อมูลประวัติการขายแบบถาวรด้วย **Java NIO / BufferedWriter & BufferedReader** ลงไฟล์ `data/sales_history.csv`
4. พัฒนาส่วนติดต่อผู้ใช้แบบกราฟิกด้วย **Java Swing (`JFrame`, `JTable`, `JComboBox`, `JCheckBox`)** และรันบน Event Dispatch Thread (`SwingUtilities.invokeLater`)

---

## โครงสร้างไฟล์ในบทนี้

- `src/Discountable.java` — อินเทอร์เฟซสำหรับคำนวณราคาหลังหักส่วนลด
- `src/InvalidOrderException.java` — Checked Exception สำหรับกรณีจำนวนไม่ถูกต้อง ตัวเลขผิดรูปแบบ ส่วนลดเกินช่วง หรือเช็กเอาต์ขณะที่ตะกร้าว่าง
- `src/MenuItem.java`, `src/Beverage.java`, `src/Bakery.java` — โครงสร้างคลาสสินค้าเชิงวัตถุจาก Lab 04 เพิ่มเมธอด `getDetails()` สำหรับแสดงในตาราง GUI
- `src/ReceiptFileManager.java` — จัดการการเขียนและอ่านประวัติการขายในไฟล์ `data/sales_history.csv` พร้อมรับมือ `IOException` อย่างปลอดภัย
- `src/CoffeePosFrame.java` — หน้าต่างหลักของระบบ Coffee POS ขนาด `850x560` รองรับการเลือกเมนู กำหนดตัวเลือก เพิ่ม/ลบรายการ คิดเงิน บันทึก CSV และเปิดดูประวัติการขาย
- `src/Main.java` — จุดเริ่มต้นโปรแกรมที่เปิด `CoffeePosFrame` ผ่าน `SwingUtilities.invokeLater(...)`
- `data/.gitkeep` — โฟลเดอร์ปลายทางสำหรับเก็บไฟล์ `sales_history.csv`

---

## วิธีคอมไพล์และรันโปรแกรม

```powershell
javac -d out src/*.java
java -cp out Main
```

> **หมายเหตุ:** ควรรันคำสั่งจากภายในโฟลเดอร์ `lab05-capstone-pos-swing` เพื่อให้ไฟล์ประวัติการขายถูกสร้างและอ่านจาก `data/sales_history.csv` โดยอัตโนมัติ

---

## ภาพหน้าจอการทำงาน (Screenshots)

### 1. หน้าต่างเริ่มต้นของโปรแกรม Coffee POS (Java Swing)
![Lab 05 Initial POS Window](./screenshots/01_initial_pos_window.png)

### 2. การเพิ่มรายการ Beverage และ Bakery พร้อมคำนวณส่วนลดอัตโนมัติในตาราง `JTable`
![Lab 05 Populated Order Table](./screenshots/02_order_populated_table.png)

### 3. การสลับตัวเลือกอัตโนมัติตามประเภทสินค้า (Bakery เปิดใช้งาน `Warm Up` และปิด `Size/Iced`)
![Lab 05 Bakery Options and Row Selection](./screenshots/03_bakery_options_and_selection.png)

### 4. หน้าต่างแสดงประวัติการขายจากไฟล์ `data/sales_history.csv`
![Lab 05 Sales History CSV](./screenshots/04_sales_history_csv.png)
