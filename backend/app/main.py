from fastapi import FastAPI

app = FastAPI(title="SafeRoute-AI")


@app.get("/health")
def health():
    return {"status": "ok"}

# TODO: POST /report  -> save image, call ml.infer.analyze(), store result in PostGIS
# TODO: GET /hazards  -> hazards near a point
