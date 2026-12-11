USE assignment5_db;
-- WHERE
SELECT student_id, student_name, department FROM Student WHERE department='ECE';
-- IN
SELECT student_id, student_name, department FROM Student WHERE department IN ('ECE','CSE');
-- BETWEEN
SELECT student_id, student_name, year_of_study FROM Student WHERE year_of_study BETWEEN 2 AND 4;
-- LIKE
SELECT student_id, student_name FROM Student WHERE student_name LIKE 'A%';
-- INNER JOIN
SELECT s.student_id,s.student_name,c.course_name,e.marks
FROM Student s
INNER JOIN Enrollment e ON s.student_id=e.student_id
INNER JOIN Course c ON e.course_id=c.course_id
ORDER BY s.student_id,c.course_id;
-- LEFT JOIN: retains all students, even those without enrollments
SELECT s.student_id,s.student_name,c.course_name
FROM Student s
LEFT JOIN Enrollment e ON s.student_id=e.student_id
LEFT JOIN Course c ON e.course_id=c.course_id
ORDER BY s.student_id,c.course_id;
-- GROUP BY, COUNT, AVG
SELECT c.course_id,c.course_name,COUNT(e.enrollment_id) AS total_students,
ROUND(AVG(e.marks),2) AS average_marks
FROM Course c LEFT JOIN Enrollment e ON c.course_id=e.course_id
GROUP BY c.course_id,c.course_name ORDER BY c.course_id;
-- HAVING
SELECT c.course_name,COUNT(e.enrollment_id) AS total_students,
ROUND(AVG(e.marks),2) AS average_marks
FROM Course c JOIN Enrollment e ON c.course_id=e.course_id
GROUP BY c.course_id,c.course_name
HAVING COUNT(e.enrollment_id)>=3 AND AVG(e.marks)>=80;
-- Students without enrollments (none in current seed data)
SELECT s.student_id,s.student_name FROM Student s
LEFT JOIN Enrollment e ON s.student_id=e.student_id
WHERE e.enrollment_id IS NULL;
