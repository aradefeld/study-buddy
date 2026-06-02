CREATE TABLE study_sets (
  id         BIGSERIAL PRIMARY KEY,
  title      VARCHAR(255) NOT NULL,
  description TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE cards (
  id           BIGSERIAL PRIMARY KEY,
  study_set_id BIGINT NOT NULL REFERENCES study_sets(id) ON DELETE CASCADE,
  front        TEXT NOT NULL,
  back         TEXT NOT NULL,
  sort_order   INT NOT NULL DEFAULT 0
);