INSERT INTO client (name) VALUES ('Alice'), ('Bob');
INSERT INTO planet (id, name) VALUES ('EARTH', 'Earth'), ('MARS', 'Mars');

INSERT INTO ticket (client_id, from_planet_id, to_planet_id, created_at)
VALUES (1, 'EARTH', 'MARS', NOW()),
       (2, 'MARS', 'EARTH', NOW());
