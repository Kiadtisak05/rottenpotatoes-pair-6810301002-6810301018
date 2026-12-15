# Review of docs/ai/l4-testcases.md

Reviewers: Nightlynight24 and Kiadtisak05. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 11 · RR-01 · 1968-10-31 คาด false | ไม่มีปัญหา ตรง @return เป็นค่าขอบก่อนเริ่มกฎ | เก็บ |
| 12 · RR-02 · 1968-11-01 คาด true | ไม่มีปัญหา ตรง @return "on or after" รวมวันนี้ เป็นค่าขอบ | เก็บ |
| 13 · RR-03 · 1968-11-02 คาด true | ไม่มีปัญหา ตรง @return กลุ่มเดียวกับ 12 แต่จับโค้ดที่เทียบแค่วันเดียวได้ | เก็บ |
| 14 · RR-04 · null | ไม่มีปัญหา ตรง @throws เป็นแถวเดียวของกลุ่ม null | เก็บ |
| 15 · RR-05 · 1929-12-31 คาด false | มีปัญหาเรื่องซ้ำกลุ่มกับ 11 ปี 1930 เป็นกฎของ Movie ไม่จำเป็นต้องเก็บวันนี้เอาไว้ | ตัด |
| 16 · IA-01 · 1968-10-31, null คาด true | ไม่มีปัญหา ตรง @return วันนั้นไม่ต้องมี rating | เก็บ |
| 17 · IA-02 · 1968-10-31, G คาด true | ไม่มีปัญหา ตรง @return เพราะมี rating | เก็บ |
| 18 · IA-03 · 1968-11-01, null คาด false | มีปัญหา @return มีสัญญาเฉพาะ true แต่ร่างคาดหวังผล false | แก้ contract แล้วเก็บ |
| 19 · IA-04 · 1968-11-01, PG คาด true | ไม่มีปัญหา ตรง @return มี rating ในวันขอบ | เก็บ |
| 20 · IA-05 · 1968-11-02, null คาด false | มีปัญหา @return มีสัญญาเฉพาะ true แต่ร่างคาดหวังผล false เหมือน และซ้ำกลุ่มกับ 18 ส่วนวันที่ 2 พ.ย. เงื่อนไขข้อที่ 13 ตรวจเรียบร้อยแล้ว | ตัด |
| 21 · IA-06 · 1968-11-02, R คาด true | มีปัญหาซ้ำคู่กลุ่มกับ 19 @return ให้ดูแค่ว่ามี rating ไหม | ตัด |
| 22 · IA-07 · null, null | มีปัญหาตรง @throws แต่ข้อที่ 23 ตรวจวันที่ null ได้แม่นยำกว่า | ตัด |
| 23 · IA-08 · null, G | ไม่มีปัญหาตรง @throws ต้อง throw แม้มี rating | เก็บ |
| 24 · IA-09 · 1929-12-31, null คาด true | มีปัญหาซ้ำคู่กลุ่มกับข้อที่ 16 ปี 1930 เป็นกฎของ Movie | ตัด |
| 28 · cutoff checks 3 วัน | มีปัญหา ค่าขอบมีเพียง 2 วัน ส่วนวันที่ 2 พ.ย. เป็นแค่ตัวแทนกลุ่มหลังเริ่มกฎ | แก้เป็น ค่าขอบ 2 วัน คือ 31 ต.ค. และ 1 พ.ย. |
| 29 · ตรวจ rating สองกลุ่มทุกวัน | มีปัญหา แม้การแบ่งกลุ่ม rating ถูก แต่ใช้ 2 พ.ย. และ null ครบคู่ ทำให้เกิดข้อมูลซ้ำ (เช่นข้อ 20, 21, 22) | แก้เป็น ตรวจทั้งมีและไม่มี rating เฉพาะ 31 ต.ค. และ 1 พ.ย. ส่วนวันที่ null ตรวจเฉพาะตอนมี rating |
| 31 · 1929-12-31 เป็นตัวแทนเพิ่ม | บอกถูกว่าไม่ใช่ขอบของ class นี้ ค่านี้จึงไม่จำเป็น | ตัด |
| 35 · Outcomes for typed inputs | ไม่จำเป็น เพราะบอกว่า contract ตัดสินครบ แต่ยังไม่สัญญากรณี false | แก้เป็น contract ยังไม่กำหนดกรณีตั้งแต่ 1 พ.ย. 1968 ที่ไม่มี rating |
| 36 · Unspecified exception details | ไม่มีปัญหา ตรง @throws สัญญาแค่ชนิด เทสต์จึงตรวจแค่ชนิด | เก็บ |
| 37 · Inputs outside these signatures | ไม่จำเป็น เพราะ Java ตรวจชนิดข้อมูลตั้งแต่ตอนคอมไพล์ จึงไม่จำเป็นสำหรับ class นี้ | ตัด |
| 38 · Assumptions | มีปัญหา เพราะอ้างว่าไม่มีการสมมุติข้อมูล แต่ทั้งข้อที่ 18 และ 20 เป็นการคาดเดาผลลัพธ์ false | แก้เป็น ร่างสมมุติว่าไม่มี rating ตั้งแต่เริ่มกฎแล้วไม่ผ่าน |

Kept: Line 23 (IA-08). A null release date throws NullPointerException even when a rating is provided, as specified in ReleasePolicy.java
Counts: แก้ 5 ตัด 7 เพิ่ม 0 เก็บ 9
Contract changed: ReleasePolicy.java, isAllowed @return. In step 2d, change “true if” to “true if and only if” to specify that a missing rating returns false when the release date is on or after 1968-11-01.