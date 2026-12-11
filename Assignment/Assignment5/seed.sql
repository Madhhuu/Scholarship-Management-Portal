USE assignment5_db;
INSERT INTO Student VALUES
(1,'Ananya','ananya@example.com','ECE',4),
(2,'Bharath','bharath@example.com','CSE',3),
(3,'Charan','charan@example.com','ECE',2),
(4,'Divya','divya@example.com','IT',4),
(5,'Ezhil','ezhil@example.com','CSE',2),
(6,'Farah','farah@example.com','EEE',3),
(7,'Gokul','gokul@example.com','ECE',1),
(8,'Harini','harini@example.com','IT',3),
(9,'Irfan','irfan@example.com','CSE',4),
(10,'Janani','janani@example.com','EEE',2);

INSERT INTO Course VALUES
(101,'Database Management Systems',4),
(102,'Java Programming',3),
(103,'Computer Networks',3),
(104,'Digital Electronics',4),
(105,'Python Programming',3);

INSERT INTO Enrollment VALUES
(1001,1,101,'2026-08-01',88),(1002,2,101,'2026-08-02',76),
(1003,3,101,'2026-08-03',91),(1004,4,102,'2026-08-01',85),
(1005,5,102,'2026-08-02',72),(1006,6,102,'2026-08-03',90),
(1007,1,103,'2026-08-04',81),(1008,7,103,'2026-08-04',69),
(1009,8,103,'2026-08-05',87),(1010,2,104,'2026-08-06',78),
(1011,3,104,'2026-08-06',84),(1012,9,104,'2026-08-07',93),
(1013,4,105,'2026-08-08',89),(1014,5,105,'2026-08-08',74),
(1015,10,105,'2026-08-09',95);
