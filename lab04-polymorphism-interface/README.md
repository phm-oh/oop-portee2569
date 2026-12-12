# Lab 04: Polymorphism, Abstract Class & Interface

## วัตถุประสงค์การเรียนรู้
1. ใช้ **Abstract Class** (`abstract class MenuItem`) เพื่อกำหนดสัญญา (Contract) บังคับให้คลาสลูกต้องเขียนเมธอด `getPreparationNote()`
2. ใช้ **Interface** (`Discountable`) เพื่อกำหนดความสามารถในการคำนวณส่วนลดที่แตกต่างกันในแต่ละประเภทสินค้า
3. เข้าใจการทำงานของ **Upcasting** และ **Dynamic Dispatch (Runtime Polymorphism)** โดยไม่ต้องใช้ `instanceof` หรือ `if-else` แยกประเภทอ็อบเจกต์

---

## อธิบาย Upcasting และ Dynamic Dispatch ใน `Main.java`

### 1. Upcasting เกิดขึ้นตรงไหน?
ในไฟล์ `src/Main.java` เราสร้างลิสต์ที่ประกาศชนิดตัวแปรเป็นคลาสแม่ `MenuItem`:

```java
ArrayList<MenuItem> orderList = new ArrayList<>();
orderList.add(new Beverage("B001", "Iced Matcha Latte", 80.00, 2, "L", true));
orderList.add(new Bakery("K001", "Butter Croissant", 55.00, 2, true));
```

การนำอ็อบเจกต์ของคลาสลูก (`Beverage` และ `Bakery`) ไปเก็บไว้ใน `ArrayList<MenuItem>` คือ **Upcasting** เพราะ Java อนุญาตให้อ้างอิงอ็อบเจกต์ของคลาสลูกผ่านตัวแปรชนิดคลาสแม่ได้โดยอัตโนมัติ (เนื่องจาก `Beverage` *IS-A* `MenuItem` และ `Bakery` *IS-A* `MenuItem`)

### 2. Dynamic Dispatch เกิดขึ้นตรงไหน?
เมื่อวนลูป `for (MenuItem item : orderList)` ใน `src/Main.java`:

```java
item.displayInfo();
double discountedSubtotal = item.applyDiscount(promoDiscount);
String prepNote = item.getPreparationNote();
```

แม้ตัวแปร `item` จะถูกประกาศเป็นชนิด `MenuItem` แต่ในขณะรันโปรแกรม (**Runtime**) JVM จะตรวจสอบว่าอ็อบเจกต์จริงในหน่วยความจำเป็น `Beverage` หรือ `Bakery` แล้วเรียกเมธอดที่ถูก `@Override` ของคลาสนั้นโดยอัตโนมัติ:
- ถ้าเป็น `Beverage` -> `applyDiscount(20.0)` จะลดเต็ม 20% และ `getPreparationNote()` จะคืนค่าขั้นตอนการชงเครื่องดื่ม
- ถ้าเป็น `Bakery` -> `applyDiscount(20.0)` จะจำกัดส่วนลดสูงสุดที่ 15% และ `getPreparationNote()` จะคืนค่าขั้นตอนการอุ่นหรือเสิร์ฟเบเกอรี่

กระบวนการเลือกเมธอดตามชนิดอ็อบเจกต์จริงขณะรันนี้เรียกว่า **Dynamic Dispatch** ซึ่งทำให้ `Main.java` ไม่จำเป็นต้องใช้ `instanceof` หรือ `if-else` แยกประเภทสินค้าเลย

---

## วิธีคอมไพล์และรันโปรแกรม

```powershell
javac -d out src/*.java
java -cp out Main
```

---

## ภาพหน้าจอการทำงาน (Screenshots)

### 1. ผลการรัน Polymorphic Order Summary (Dynamic Dispatch)
![Lab 04 Polymorphic Output](./screenshots/01_polymorphic_output.png)

### 2. อินเทอร์เฟซ `Discountable.java` และคลาสนามธรรม `MenuItem.java`
![Lab 04 Discountable and Abstract MenuItem](./screenshots/02_discountable_and_abstract_menuitem.png)

### 3. โค้ด `Main.java` (Upcasting & Dynamic Dispatch โดยไม่ใช้ `instanceof`)
![Lab 04 Main Upcasting and Dynamic Dispatch](./screenshots/03_main_upcasting_dynamic_dispatch.png)

### 4. โค้ด `Bakery.java` (จำกัดส่วนลดสูงสุด 15% และ `getPreparationNote()`)
![Lab 04 Bakery Discount Cap](./screenshots/04_bakery_discount_cap.png)
