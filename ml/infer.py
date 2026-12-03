"""Pothole inference: photo in, count / severity / confidence / GPS out.

Usage (from the ml/ folder):  py infer.py photo.jpg
"""
import sys
from pathlib import Path

import cv2
from PIL import Image
from ultralytics import YOLO

MODEL_PATH = Path(__file__).parent / "weights" / "best_v8n_baseline.pt"
model = YOLO(str(MODEL_PATH))


def get_gps(path):
    """Return (lat, lon) from the photo's EXIF data, or None."""
    gps = Image.open(path).getexif().get_ifd(0x8825)
    if not gps or 2 not in gps or 4 not in gps:
        return None

    def deg(v):
        d, m, s = (float(x) for x in v)
        return d + m / 60 + s / 3600

    lat, lon = deg(gps[2]), deg(gps[4])
    if gps.get(1) == "S":
        lat = -lat
    if gps.get(3) == "W":
        lon = -lon
    return lat, lon


def severity(boxes, img_w, img_h):
    """Rule-based starting point (provisional): largest pothole's share of the image, bumped by count."""
    if not boxes:
        return "None"
    largest = max((x2 - x1) * (y2 - y1) for x1, y1, x2, y2 in boxes) / (img_w * img_h)
    level = 0 if largest < 0.05 else 1 if largest < 0.20 else 2
    if len(boxes) >= 3:
        level = min(level + 1, 2)
    return ["Low", "Medium", "High"][level]


def analyze(path, conf=0.4, save_to=None):
    r = model.predict(path, conf=conf, verbose=False)[0]
    h, w = r.orig_shape
    boxes = r.boxes.xyxy.tolist()
    if save_to:
        cv2.imwrite(save_to, r.plot())
    return {
        "pothole_count": len(boxes),
        "severity": severity(boxes, w, h),
        "max_confidence": round(max(r.boxes.conf.tolist(), default=0), 2),
        "gps": get_gps(path),
    }


if __name__ == "__main__":
    print(analyze(sys.argv[1], save_to="result.jpg"))
