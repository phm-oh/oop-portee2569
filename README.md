# Coffee POS — เฉลยปฏิบัติการรายวิชาการเขียนโปรแกรมเชิงวัตถุด้วยภาษา Java (18 สัปดาห์)

คลังโค้ดนี้รวบรวมเฉลยปฏิบัติการครบทั้ง **5 ปฏิบัติการ (Labs)** สำหรับนักศึกษาอาชีวศึกษาสาขาเทคโนโลยีสารสนเทศ (IT) โดยออกแบบให้ใช้โดเมนเดียวกันตลอดทั้งหลักสูตรคือ **ระบบขายหน้าร้านกาแฟ (Coffee POS)** เพื่อให้นักศึกษาเห็นวิวัฒนาการของโครงสร้างซอฟต์แวร์ตั้งแต่คลาสพื้นฐานไปจนถึงโปรแกรมหน้าจอ GUI ที่บันทึกข้อมูลลงไฟล์ได้จริง

---

## โครงสร้างคลังโค้ดและแผนการเรียนรู้ 18 สัปดาห์

| โฟลเดอร์ | หัวข้อหลัก (OOP Concepts) | สัปดาห์ที่แนะนำ | สิ่งที่พัฒนาในระบบ Coffee POS |
| :--- | :--- | :---: | :--- |
| [`lab01-class-object/`](./lab01-class-object/) | Class, Object, Overloaded Constructors (`this`), Methods | สัปดาห์ที่ 1–3 | สร้างคลาส `MenuItem` สำหรับเก็บรายการสินค้าและพิมพ์ใบเสร็จอย่างง่าย |
| [`lab02-encapsulation-arraylist/`](./lab02-encapsulation-arraylist/) | Encapsulation (`private`), Validation, `ArrayList` | สัปดาห์ที่ 4–6 | ป้องกันข้อมูลด้วย Getter/Setter + Exception และจัดการรายการสั่งซื้อด้วย `OrderManager` |
| [`lab03-inheritance/`](./lab03-inheritance/) | Inheritance (`extends`), `super`, Method Overriding, UML | สัปดาห์ที่ 7–9 | แยกประเภทสินค้าเป็น `Beverage` (ขนาด/ร้อน-เย็น) และ `Bakery` (อุ่นร้อน) จากคลาสแม่ `MenuItem` |
| [`lab04-polymorphism-interface/`](./lab04-polymorphism-interface/) | Abstract Class, Interface, Upcasting, Dynamic Dispatch | สัปดาห์ที่ 10–13 | ใช้ `abstract MenuItem` + อินเทอร์เฟซ `Discountable` จัดการรายการผสมในลิสต์เดียวโดยไม่ใช้ `instanceof` |
| [`lab05-capstone-pos-swing/`](./lab05-capstone-pos-swing/) | Custom Exception, File I/O (CSV), Java Swing GUI | สัปดาห์ที่ 14–18 | โปรแกรม Coffee POS หน้าจอ Java Swing พร้อมบันทึกและเรียกดูประวัติการขายจากไฟล์ `sales_history.csv` |

---

## ความต้องการของระบบ (Prerequisites)

- **Java Development Kit (JDK) 17 ขึ้นไป** (แนะนำ JDK 17 หรือ JDK 21 LTS)
- ไม่ต้องติดตั้งไลบรารีภายนอกหรือ Build Tool ใด ๆ (Zero-dependency, Default Package)
- สามารถเปิดได้ทันทีใน **IntelliJ IDEA**, **VS Code** หรือคอมไพล์ผ่าน Command Line

---

## วิธีคอมไพล์และรันโปรแกรม (Command Line)

เข้าไปในโฟลเดอร์ของแต่ละ Lab แล้วรันคำสั่งต่อไปนี้ (ตัวอย่างสำหรับ Lab 01):

### บน Windows (PowerShell)
```powershell
cd lab01-class-object
javac -d out src/*.java
java -cp out Main
```

### บน macOS / Linux (Bash / Zsh)
```bash
cd lab01-class-object
javac -d out src/*.java
java -cp out Main
```

> **หมายเหตุ:** สำหรับ `lab05-capstone-pos-swing` เมื่อรัน `java -cp out Main` จะเปิดหน้าต่างโปรแกรม **Coffee POS (Java Swing)** ขึ้นมาให้ใช้งาน และไฟล์ประวัติการขายจะถูกบันทึกไว้ที่ `lab05-capstone-pos-swing/data/sales_history.csv`

---

## ประวัติ Commit ตามลำดับการเรียน

คลังโค้ดนี้จัดทำ Git Commit แยกตามลำดับบทเรียนทั้ง 5 ปฏิบัติการ (`feat(lab01)` ถึง `feat(lab05)`) เพื่อให้นักศึกษาและผู้สอนสามารถตรวจสอบความก้าวหน้าของโค้ดในแต่ละช่วงได้อย่างชัดเจน
