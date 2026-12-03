# Table 2: Split statistics (split by source photo, no leakage)

| Split | Images | Empty label files (clean roads) | Boxes |
|---|---|---|---|
| Train | 942 | 331 (35%) | 1,427 |
| Valid | 62 | 10 | 135 |
| Test | 62 | 16 | 143 |

236 extra augmented copies of validation/test photos were set aside.
Two test images were skipped by YOLO (labels mix polygon and box rows), so test evaluation covers 60 images and 139 potholes.
