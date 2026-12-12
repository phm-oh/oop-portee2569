# Lab 02: Encapsulation, Validation & ArrayList

## วัตถุประสงค์การเรียนรู้
1. ประยุกต์ใช้หลักการ **Encapsulation (การห่อหุ้มข้อมูล)** โดยเปลี่ยนตัวแปรในคลาสเป็น `private` และเข้าถึงผ่านเมธอด **Getter / Setter**
2. ตรวจสอบความถูกต้องของข้อมูล (Data Validation) ด้วย `IllegalArgumentException` เพื่อป้องกันไม่ให้อ็อบเจกต์มีสถานะที่ไม่ถูกต้อง (เช่น ราคาติดลบ จำนวนสินค้าเป็น 0 หรือชื่อว่าง)
3. ใช้ `ArrayList<MenuItem>` ภายในคลาส `OrderManager` เพื่อจัดเก็บ ค้นหา ลบ และสรุปยอดรายการสั่งซื้อแบบยืดหยุ่น

---

## โครงสร้างไฟล์ในบทนี้

- `src/MenuItem.java` — ปรับปรุงจาก Lab 01 ให้ทุกฟิลด์เป็น `private` พร้อม Setter ที่ตรวจสอบเงื่อนไขอย่างเข้มงวด:
  - `setPrice(double price)` ปฏิเสธค่าติดลบ (`price < 0`)
  - `setQuantity(int quantity)` ปฏิเสธค่าที่น้อยกว่าหรือเท่ากับศูนย์ (`quantity <= 0`)
  - `setName(String name)` ปฏิเสธค่า `null` หรือข้อความว่าง (`name.isBlank()`)
- `src/OrderManager.java` — คลาสจัดการตะกร้าสินค้า ห่อหุ้ม `private ArrayList<MenuItem> items` พร้อมเมธอด:
  - `addItem(MenuItem item)` เพิ่มรายการสินค้าเข้าตะกร้า
  - `findById(String itemId)` ค้นหารายการสินค้าจากรหัส
  - `removeById(String itemId)` ลบรายการสินค้าตามรหัส
  - `calculateGrandTotal()` คำนวณยอดรวมทั้งหมด
  - `printOrderSummary()` พิมพ์ตารางสรุปรายการสั่งซื้อ
- `src/Main.java` — สาธิตการเพิ่มรายการ ค้นหา ลบสินค้า และทดสอบการโยน `IllegalArgumentException` ด้วย `try-catch` เมื่อส่งค่าที่ไม่ถูกต้อง

---

## วิธีคอมไพล์และรันโปรแกรม

```powershell
javac -d out src/*.java
java -cp out Main
```
