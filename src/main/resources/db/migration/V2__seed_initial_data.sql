INSERT INTO students (matric_number, name, email) VALUES
('A23CS001', 'Ahmad Hakim', 'ahmad@student.edu.my'),
('A23CS002', 'Nur Aisyah', 'aisyah@student.edu.my'),
('A23CS003', 'Tan Wei Jian', 'weijian@student.edu.my'),
('A23CS004', 'Lim Mei Ling', 'meiling@student.edu.my'),
('A23CS005', 'Kumar Raj', 'kumar@student.edu.my');

INSERT INTO events (
    title, description, venue,
    start_datetime, end_datetime,
    max_capacity, registration_deadline
) VALUES
(
    'Introduction to Artificial Intelligence',
    'An introductory talk on AI and machine learning.',
    'Lecture Hall 1',
    '2027-01-15 09:00:00',
    '2027-01-15 12:00:00',
    20,
    '2027-01-12 23:59:59'
),
(
    'Web Development Workshop',
    'A hands-on workshop covering HTML, CSS, and JavaScript.',
    'Computer Lab 2',
    '2027-01-20 14:00:00',
    '2027-01-20 17:00:00',
    30,
    '2027-01-18 23:59:59'
),
(
    'Career Preparation Seminar',
    'A seminar covering resume writing and interview preparation.',
    'Auditorium',
    '2027-02-05 10:00:00',
    '2027-02-05 13:00:00',
    50,
    '2027-02-02 23:59:59'
);

INSERT INTO registrations (student_id, event_id, status) VALUES
(1, 1, 'CONFIRMED'),
(2, 1, 'CONFIRMED'),
(3, 1, 'PENDING'),
(4, 1, 'CANCELLED'),
(1, 2, 'CONFIRMED'),
(3, 2, 'PENDING'),
(5, 2, 'CONFIRMED'),
(2, 3, 'CONFIRMED'),
(4, 3, 'CANCELLED');
