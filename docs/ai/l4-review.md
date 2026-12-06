# Review of docs/ai/l4-testcases.md

Reviewers: Nightlynight24 and Kiadtisak05. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | Test case                                                | ผลที่ร่างคาด           | ผลจากโค้ดปัจจุบัน                            |
| ------------ | -------------------------------------------------------- | ---------------------- | -------------------------------------------- |
| 11, 15       | `RR-01`, `RR-05` วันที่ก่อนเริ่มกฎ                       | `false`                | `false` → ผ่าน                               |
| 12–13        | `RR-02`, `RR-03` ตรงวันเริ่มกฎและวันถัดไป                | `true`                 | `false` → ล้ม                                |
| 14           | `RR-04` วันที่เป็น `null`                                | `NullPointerException` | โยน exception → ผ่าน                         |
| 16–17        | `IA-01`, `IA-02` ก่อนวันเริ่มกฎ ทั้งมีและไม่มี rating    | `true`                 | `false` → ล้ม                                |
| 18, 20       | `IA-03`, `IA-05` ตั้งแต่วันเริ่มกฎและไม่มี rating        | `false`                | `false` → ผ่าน แต่ `@return` ยังต้องทำให้ชัด |
| 19, 21       | `IA-04`, `IA-06` ตั้งแต่วันเริ่มกฎและมี rating           | `true`                 | `false` → ล้ม                                |
| 22–23        | `IA-07`, `IA-08` วันที่เป็น `null` ทั้งมีและไม่มี rating | `NullPointerException` | โยน exception → ผ่าน                         |
| 24           | `IA-09` วันที่ `1929-12-31` และไม่มี rating              | `true`                 | `false` → ล้ม                                |

Kept: [[Line 23 (IA-08). A null release date throws NullPointerException even when a rating is provided, as specified in TODO 1.5.]]
Counts: แก้ 3 ตัด 2 เพิ่ม 0 เก็บ 1
Contract changed: [[ThaReleasePolicy.java, isAllowed @return (TODO 1.4). In step 2d, change “true if” to “true if and only if” to specify that a missing rating returns false when the release date is on or after 1968-11-01.]]
