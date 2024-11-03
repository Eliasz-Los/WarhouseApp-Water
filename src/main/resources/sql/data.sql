-- Nodig in begin anders werkt uuid_generate_v4() niet, omdat deze funcite bij default af staat
-- CREATE EXTENSION IF NOT EXISTS "uuid-ossp"; Werkt niet lol
-- Enable the pgcrypto extension ANDERE manier
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Insert dummy data for Laadkade
INSERT INTO laadkade (id, locatie)
VALUES (gen_random_uuid(), 'Antwerpen'),
       (gen_random_uuid(), 'Rotterdam');

-- Insert dummy data for Schip
INSERT INTO Schip (id, naam, schip_nr, capaciteit_in_ton, aankoop_order_nr,grondstof_type,status, laadkade_id)
VALUES (gen_random_uuid(), 'Schip 1', 1, 1000.0, 8,'Cement','DOCKED',
        (select id from laadkade where locatie = 'Antwerpen')),
       (gen_random_uuid(), 'Schip 2', 2, 2000.0, 9,'Slak' ,'DOCKED',
        (select id from laadkade where locatie = 'Rotterdam'));

-- Insert dummy data for Inspectieoperatie
INSERT INTO Inspectieoperatie (id, schip_nr, tijd_stip, goedgekeurd)
VALUES (gen_random_uuid(), 1, '2024-12-01T10:00:00', true),
       (gen_random_uuid(), 2, '2024-12-02T14:00:00', true),
       (gen_random_uuid(), 30, '2024-12-01T10:00:00', false);

-- Insert dummy data for Bunkeroperatie
INSERT INTO Bunkeroperatie (id, schip_nr, tijd_stip, status)
VALUES (gen_random_uuid(), 1, '2024-12-01T12:00:00', 'COMPLETED'),
       (gen_random_uuid(), 2, '2024-12-02T16:00:00', 'IN_PROGRESS'),
       (gen_random_uuid(), 30, '2024-12-01T12:00:00', 'SCHEDULED'),
       (gen_random_uuid(), 31, '2024-12-01T12:00:00', 'SCHEDULED'),
       (gen_random_uuid(), 32, '2024-12-01T12:00:00', 'SCHEDULED'),
       (gen_random_uuid(), 33, '2024-12-01T12:00:00', 'SCHEDULED');

-- Insert dummy data for Dockoperatie
INSERT INTO Dockoperatie (id, arriveer_tijd, vertrek_tijd, schip_nr,inspectieoperatie_id, bunkeroperatie_id, laadkade_id)
VALUES (gen_random_uuid(), '2024-12-01T09:00:00', '2024-12-01T14:00:00',1,
        (select id from Inspectieoperatie where schip_nr = 1),
        (select id from Bunkeroperatie where schip_nr = 1),
        (select id from laadkade where locatie = 'Antwerpen')),
       (gen_random_uuid(), '2024-12-02T10:00:00', '2024-12-02T17:00:00',2,
        (select id from Inspectieoperatie where schip_nr = 2),
        (select id from Bunkeroperatie where schip_nr = 2),
        (select id from laadkade where locatie = 'Rotterdam'));
