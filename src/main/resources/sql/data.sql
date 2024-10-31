-- Insert dummy data for Laadkade
INSERT INTO laadkade (id, Locatie) VALUES
('1e7d1e2e-1e7d-1e2e-1e7d-1e2e1e7d1e2e', 'Haven 1'),
('2e7d2e2e-2e7d-2e2e-2e7d-2e2e2e7d2e2e', 'Haven 2');

-- Insert dummy data for Schip
INSERT INTO Schip (id, naam, capaciteit, status, laadkade_id) VALUES
('3e7d3e3e-3e7d-3e3e-3e7d-3e3e3e7d3e3e', 'Schip 1', 1000.0, 'DOCKED', '1e7d1e2e-1e7d-1e2e-1e7d-1e2e1e7d1e2e'),
('4e7d4e4e-4e7d-4e4e-4e7d-4e4e4e7d4e4e', 'Schip 2', 2000.0, 'LOADING', '2e7d2e2e-2e7d-2e2e-2e7d-2e2e2e7d2e2e');

-- Insert dummy data for Inspectieoperatie
INSERT INTO Inspectieoperatie (id, schipNr, tijdStip, isGoedgekeurd) VALUES
('5e7d5e5e-5e7d-5e5e-5e7d-5e5e5e7d5e5e', 1, '2023-10-01T10:00:00', true),
('6e7d6e6e-6e7d-6e6e-6e7d-6e6e6e7d6e6e', 2, '2023-10-02T11:00:00', false);

-- Insert dummy data for Bunkeroperatie
INSERT INTO Bunkeroperatie (id, schipNr, tijdStip, status) VALUES
('7e7d7e7e-7e7d-7e7e-7e7d-7e7e7e7d7e7e', 1, '2023-10-01T12:00:00', 'SCHEDULED'),
('8e7d8e8e-8e7d-8e8e-8e7d-8e8e8e7d8e8e', 2, '2023-10-02T13:00:00', 'IN_PROGRESS');

-- Insert dummy data for Dockoperatie
INSERT INTO Dockoperatie (id, arriveerTijd, vertrekTijd, inspectieoperatie_id, bunkeroperatie_id) VALUES
('9e7d9e9e-9e7d-9e9e-9e7d-9e9e9e7d9e9e', '2023-10-01T09:00:00', '2023-10-01T18:00:00', '5e7d5e5e-5e7d-5e5e-5e7d-5e5e5e7d5e5e', '7e7d7e7e-7e7d-7e7e-7e7d-7e7e7e7d7e7e'),
('ae7daeae-ae7d-aeae-ae7d-aeaeae7daeae', '2023-10-02T10:00:00', '2023-10-02T19:00:00', '6e7d6e6e-6e7d-6e6e-6e7d-6e6e6e7d6e6e', '8e7d8e8e-8e7d-8e8e-8e7d-8e8e8e7d8e8e');
