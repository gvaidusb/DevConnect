-- Optional PostgreSQL seed data for local API testing.
-- Safe to run repeatedly; existing name/category pairs are not duplicated.
INSERT INTO skills (name, category)
SELECT seed.name, seed.category
FROM (VALUES
    ('Go', 'Backend'),
    ('Java', 'Backend'),
    ('Spring Boot', 'Backend'),
    ('PostgreSQL', 'Database'),
    ('React', 'Frontend')
) AS seed(name, category)
WHERE NOT EXISTS (
    SELECT 1 FROM skills existing
    WHERE lower(existing.name) = lower(seed.name)
      AND lower(existing.category) = lower(seed.category)
);
