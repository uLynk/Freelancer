CREATE TABLE freelancers (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL UNIQUE,
  display_name TEXT NOT NULL,
  headline TEXT,
  bio TEXT,
  hourly_rate NUMERIC(10,2),
  currency VARCHAR(3),
  public_profile BOOLEAN DEFAULT TRUE,
  rating_avg NUMERIC(3,2) DEFAULT 0,
  rating_count INTEGER DEFAULT 0,
  created_at TIMESTAMPTZ DEFAULT now(),
  updated_at TIMESTAMPTZ DEFAULT now()
);

CREATE TABLE skills (
  id UUID PRIMARY KEY,
  freelancer_id UUID REFERENCES freelancers(id) ON DELETE CASCADE,
  name TEXT NOT NULL,
  level TEXT
);
