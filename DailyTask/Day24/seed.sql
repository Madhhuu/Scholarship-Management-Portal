USE scholarship_portal;

INSERT INTO students VALUES
('STU001', 'Arun', 8.5, 200000),
('STU002', 'Priya', 9.1, 150000),
('STU003', 'Kavin', 7.8, 350000),
('STU004', 'Divya', 8.9, 250000);

INSERT INTO scholarships VALUES
('SCH001', 'Merit Scholarship', 50000),
('SCH002', 'Need Based Scholarship', 30000);

INSERT INTO applications VALUES
('APP001', 'STU001', 'SCH001', 'VERIFIED'),
('APP002', 'STU002', 'SCH001', 'SUBMITTED'),
('APP003', 'STU003', 'SCH002', 'CORRECTION_REQUIRED'),
('APP004', 'STU004', 'SCH002', 'VERIFIED'),
('APP005', 'STU001', 'SCH002', 'SUBMITTED');