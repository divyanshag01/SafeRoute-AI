# Project progress log

Maintained on the `project-updates` branch. Newest entries first.

## Status (2 December 2026): about 18% complete

| Phase | Weight | Done | Status |
|---|---|---|---|
| 0. Literature survey | 5% | 0% | Skipped for now; needs 3-4 papers for one slide |
| 1. Dataset | 8% | ~7% | Public dataset verified and split; Mathura photos to collect |
| 2. AI models | 22% | ~11% | Detector trained and tested; severity logic in `ml/infer.py` (provisional) |
| 3. Backend and database | 15% | 0% | Scaffold added, not yet wired |
| 4 to 8. Complaint, safety scoring and routing, frontend, testing, documentation | 50% | 0% | Planned |

## Log

- **2 Dec 2026:** Baseline YOLOv8n trained (50 epochs). Test (60 images): precision 0.844, recall 0.647, mAP50 0.754, mAP50-95 0.333. Repo structure created. 100-epoch YOLOv8s run started in Colab.
- **Late Nov 2026:** Scope frozen (potholes, Mathura). Dataset `pothole-vhmow` v18 chosen; leak-free split by source photo (train 942 / valid 62 / test 62).

## Known limitations

- Potholes only; recall about 65%; false alarms on snow and night glare at low confidence.
- Training photos appear mostly Korean roads; Mathura performance untested.
- Severity is rule-based and provisional.

## Figures and tables checklist

See `docs/figures/` and `docs/tables/`. Planned names: `fig01_architecture` ... `fig13_demo_screenshot`, `table01_dataset_summary` ... `table06_literature`.
