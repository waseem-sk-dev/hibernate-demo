-- Insert 20 Students (id auto-generated)
INSERT INTO students (name, email) VALUES ('Alice', 'alice@gmail.com');
INSERT INTO students (name, email) VALUES ('Bob', 'bob@yahoo.com');
INSERT INTO students (name, email) VALUES ('Charlie', 'charlie@gmail.com');
INSERT INTO students (name, email) VALUES ('David', 'david@outlook.com');
INSERT INTO students (name, email) VALUES ('Eve', 'eve@gmail.com');
INSERT INTO students (name, email) VALUES ('Frank', 'frank@hotmail.com');
INSERT INTO students (name, email) VALUES ('Grace', 'grace@gmail.com');
INSERT INTO students (name, email) VALUES ('Henry', 'henry@yahoo.com');
INSERT INTO students (name, email) VALUES ('Ivy', 'ivy@outlook.com');
INSERT INTO students (name, email) VALUES ('Jack', 'jack@gmail.com');
INSERT INTO students (name, email) VALUES ('Kate', 'kate@yahoo.com');
INSERT INTO students (name, email) VALUES ('Leo', 'leo@gmail.com');
INSERT INTO students (name, email) VALUES ('Alice', 'maya@hotmail.com');
INSERT INTO students (name, email) VALUES ('Noah', 'noah@outlook.com');
INSERT INTO students (name, email) VALUES ('Olivia', 'olivia@gmail.com');
INSERT INTO students (name, email) VALUES ('Paul', 'paul@yahoo.com');
INSERT INTO students (name, email) VALUES ('Alice', 'quinn@gmail.com');
INSERT INTO students (name, email) VALUES ('Ruby', 'ruby@hotmail.com');
INSERT INTO students (name, email) VALUES ('Sam', 'sam@outlook.com');
INSERT INTO students (name, email) VALUES ('Tina', 'tina@gmail.com');

-- Insert Courses
INSERT INTO courses (id, title) VALUES (101, 'Java Basics');
INSERT INTO courses (id, title) VALUES (102, 'Spring Boot Mastery');
INSERT INTO courses (id, title) VALUES (103, 'Database Design');
INSERT INTO courses (id, title) VALUES (104, 'Hibernate Deep Dive');
INSERT INTO courses (id, title) VALUES (105, 'Angular Fundamentals');
INSERT INTO courses (id, title) VALUES (106, 'REST API Development');
INSERT INTO courses (id, title) VALUES (107, 'Microservices Architecture');
INSERT INTO courses (id, title) VALUES (108, 'Docker & Kubernetes');

-- Map Students to Courses (assuming student IDs will be 1-20 after auto-generation)
-- Alice (1) - Full Stack Developer
INSERT INTO student_course (student_id, course_id) VALUES (1, 101);
INSERT INTO student_course (student_id, course_id) VALUES (1, 102);
INSERT INTO student_course (student_id, course_id) VALUES (1, 105);
INSERT INTO student_course (student_id, course_id) VALUES (1, 106);

-- Bob (2) - Backend Focus
INSERT INTO student_course (student_id, course_id) VALUES (2, 101);
INSERT INTO student_course (student_id, course_id) VALUES (2, 103);
INSERT INTO student_course (student_id, course_id) VALUES (2, 104);

-- Charlie (3) - DevOps Enthusiast
INSERT INTO student_course (student_id, course_id) VALUES (3, 104);
INSERT INTO student_course (student_id, course_id) VALUES (3, 107);
INSERT INTO student_course (student_id, course_id) VALUES (3, 108);

-- David (4) - Well Rounded
INSERT INTO student_course (student_id, course_id) VALUES (4, 101);
INSERT INTO student_course (student_id, course_id) VALUES (4, 102);
INSERT INTO student_course (student_id, course_id) VALUES (4, 103);
INSERT INTO student_course (student_id, course_id) VALUES (4, 106);

-- Eve (5) - Database Specialist
INSERT INTO student_course (student_id, course_id) VALUES (5, 103);
INSERT INTO student_course (student_id, course_id) VALUES (5, 104);

-- Frank (6) - Spring Expert
INSERT INTO student_course (student_id, course_id) VALUES (6, 101);
INSERT INTO student_course (student_id, course_id) VALUES (6, 102);
INSERT INTO student_course (student_id, course_id) VALUES (6, 106);
INSERT INTO student_course (student_id, course_id) VALUES (6, 107);

-- Grace (7) - Frontend Focus
INSERT INTO student_course (student_id, course_id) VALUES (7, 105);
INSERT INTO student_course (student_id, course_id) VALUES (7, 106);

-- Henry (8) - Java Specialist
INSERT INTO student_course (student_id, course_id) VALUES (8, 101);
INSERT INTO student_course (student_id, course_id) VALUES (8, 102);
INSERT INTO student_course (student_id, course_id) VALUES (8, 104);

-- Ivy (9) - Microservices Focus
INSERT INTO student_course (student_id, course_id) VALUES (9, 102);
INSERT INTO student_course (student_id, course_id) VALUES (9, 106);
INSERT INTO student_course (student_id, course_id) VALUES (9, 107);
INSERT INTO student_course (student_id, course_id) VALUES (9, 108);

-- Jack (10) - Beginner
INSERT INTO student_course (student_id, course_id) VALUES (10, 101);
INSERT INTO student_course (student_id, course_id) VALUES (10, 105);

-- Kate (11) - Full Stack
INSERT INTO student_course (student_id, course_id) VALUES (11, 101);
INSERT INTO student_course (student_id, course_id) VALUES (11, 103);
INSERT INTO student_course (student_id, course_id) VALUES (11, 105);
INSERT INTO student_course (student_id, course_id) VALUES (11, 106);

-- Leo (12) - Database & Backend
INSERT INTO student_course (student_id, course_id) VALUES (12, 103);
INSERT INTO student_course (student_id, course_id) VALUES (12, 104);
INSERT INTO student_course (student_id, course_id) VALUES (12, 106);

-- Maya (13) - Modern Stack
INSERT INTO student_course (student_id, course_id) VALUES (13, 102);
INSERT INTO student_course (student_id, course_id) VALUES (13, 105);
INSERT INTO student_course (student_id, course_id) VALUES (13, 107);

-- Noah (14) - Infrastructure Focus
INSERT INTO student_course (student_id, course_id) VALUES (14, 107);
INSERT INTO student_course (student_id, course_id) VALUES (14, 108);

-- Olivia (15) - Comprehensive Learning
INSERT INTO student_course (student_id, course_id) VALUES (15, 101);
INSERT INTO student_course (student_id, course_id) VALUES (15, 102);
INSERT INTO student_course (student_id, course_id) VALUES (15, 103);
INSERT INTO student_course (student_id, course_id) VALUES (15, 104);
INSERT INTO student_course (student_id, course_id) VALUES (15, 105);

-- Paul (16) - API Development
INSERT INTO student_course (student_id, course_id) VALUES (16, 101);
INSERT INTO student_course (student_id, course_id) VALUES (16, 106);
INSERT INTO student_course (student_id, course_id) VALUES (16, 107);

-- Quinn (17) - Starting Journey
INSERT INTO student_course (student_id, course_id) VALUES (17, 101);
INSERT INTO student_course (student_id, course_id) VALUES (17, 103);

-- Ruby (18) - Advanced Learner
INSERT INTO student_course (student_id, course_id) VALUES (18, 104);
INSERT INTO student_course (student_id, course_id) VALUES (18, 107);
INSERT INTO student_course (student_id, course_id) VALUES (18, 108);

-- Sam (19) - Frontend Specialist
INSERT INTO student_course (student_id, course_id) VALUES (19, 105);
INSERT INTO student_course (student_id, course_id) VALUES (19, 106);

-- Tina (20) - Enterprise Focus
INSERT INTO student_course (student_id, course_id) VALUES (20, 102);
INSERT INTO student_course (student_id, course_id) VALUES (20, 104);
INSERT INTO student_course (student_id, course_id) VALUES (20, 107);
INSERT INTO student_course (student_id, course_id) VALUES (20, 108);