CREATE EXTENSION IF NOT EXISTS postgis;

CREATE TABLE IF NOT EXISTS hazard_reports (
  id SERIAL PRIMARY KEY,
  hazard_type TEXT DEFAULT 'pothole',
  severity TEXT,
  confidence REAL,
  image_path TEXT,
  location GEOGRAPHY(Point, 4326),
  status TEXT DEFAULT 'open',
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE INDEX IF NOT EXISTS hazard_reports_location_idx
  ON hazard_reports USING GIST (location);
