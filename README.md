# SafeRoute-AI

AI-powered public hazard detection, reporting and road safety navigation system.
Final Year B.Tech (CSE) project, GLA University, Mathura, session 2026-27.

**Current MVP scope:** pothole detection, reporting and map (Mathura region).
Other hazards (waterlogging, open manholes, fallen trees) and safety-aware routing are planned extensions.

## Repository layout

| Folder | Purpose |
|---|---|
| `ml/` | Model weights, inference script, training notebooks, dataset config |
| `backend/` | FastAPI app, PostgreSQL + PostGIS (Docker), SQL schema |
| `frontend/` | Upload page and Leaflet hazard map |
| `docs/` | Progress log, figures, tables, report and slide drafts, synopsis |
| `data/` | Local datasets (not committed, see `data/README.md`) |

## Branches

| Branch | Use |
|---|---|
| `main` | Stable, presentable state. Merge into it via pull request |
| `ml` | Model training and inference work |
| `backend` | API and database work |
| `frontend` | UI and map work |
| `project-updates` | Information updates: progress log, figures, tables, report and slides |

## Quick start (inference)

```
py -m pip install -r ml/requirements.txt
cd ml
py infer.py path/to/photo.jpg
```

## Credits

Training data: Pothole dataset `pothole-vhmow` v18 by `yeeun-kim-fyvoj`, Roboflow Universe, licence CC BY 4.0.
Model: Ultralytics YOLOv8.
