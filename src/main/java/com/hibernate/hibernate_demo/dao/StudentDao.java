package com.hibernate.hibernate_demo.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.hibernate.hibernate_demo.model.Student;
import com.hibernate.hibernate_demo.util.SessionFactoryUtil;

public class StudentDao {
	private static final Logger logger = LoggerFactory.getLogger(StudentDao.class);

	public void createStudent(Student studentData) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Transaction tx = session.beginTransaction();

			Student student = studentData;
			session.save(student);

			tx.commit();
			logger.info("\nStudent saved: {}", student);
		}
	}

	public void updateStudent(Long studentId) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Transaction tx = session.beginTransaction();
			try {
				Student student = session.get(Student.class, studentId);
				if (student == null) {
					logger.error("\nStudent with id {} not found!", studentId);
					return;
				}
				logger.info("\nBefore update: {}", student);

				student.setName("Avinash");
				session.update(student);

				tx.commit();
				logger.info("\nAfter update: {}", student);
			} catch (Exception e) {
				tx.rollback();
				logger.error("\nFailed to update student with id {}", studentId, e);
				throw e;
			}
		}
	}

	public void deleteStudent(Long studentId) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Transaction tx = session.beginTransaction();
			try {
				Student student = session.get(Student.class, studentId);
				if (student == null) {
					logger.error("\nStudent with id {} not found!", studentId);
					return;
				}
				logger.info("\nDeleting: ", student);
				session.remove(student);
				tx.commit();
				logger.info("\nStudent with id {} deleted successfully!", studentId);
			} catch (Exception e) {
				tx.rollback();
				logger.error("\nFailed to delete student with id {}", studentId, e);
				throw e;
			}
		}
	}

	@SuppressWarnings("unchecked")
	public void addMultipleStudents(List<Student> studentList) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Transaction tx = session.beginTransaction();
			try {
				logger.info("\nAdding {} students to database", studentList.size());
				studentList.forEach(session::save);
				tx.commit();
				studentList.forEach(s -> logger.info("Saved student: {}", s));
				logger.info("\nsuccessfully added {} students", studentList.size());
			} catch (Exception e) {
				tx.rollback();
				logger.error("\nFailed to add multiple students", e);
				throw e;
			}
		}
	}

	public void demonstrateGetVsLoad(Long existingId, Long nonExistentId) {
		try (Session session = SessionFactoryUtil.getSession()) {

			logger.info("\n===== session.get() Demo =====");
			// get() returns null if entity not found
			Student nonExistentGet = session.get(Student.class, nonExistentId);
			logger.info("get() non-existent ID{}: {} ", nonExistentId, nonExistentGet);

			Student studentGet = session.get(Student.class, existingId);
			if (studentGet != null) {
				logger.info("get() result for Id{}: {} ", existingId, studentGet);
				logger.info("Name accessed immediately: {}", studentGet.getName());
			} else {
				logger.warn("Student with id {} not found using get()", existingId);
			}

			logger.info("\n===== session.load() Demo =====");
			// load() always returns a proxy
			Student studentLoad = session.load(Student.class, existingId);
			logger.info("load() id{} proxy:{}", existingId, studentLoad);
			logger.info("Proxy class:{} ", studentLoad.getClass().getName());
			logger.info("Accessing name (triggers DB query):{} ", studentLoad.getName());

			// load() throws ObjectNotFoundException if object doesn’t exist
			try {
				Student nonExistentLoad = session.load(Student.class, nonExistentId);
				logger.info("Accessing property of non-existent id{} object:{} ", nonExistentId,
						nonExistentLoad.getName());
			} catch (ObjectNotFoundException e) {
				logger.error("\nObjectNotFoundException:{} ", e.getMessage());
			}
		} catch (Exception e) {
			logger.error("Error during get() vs load() demonstration", e);
		}
	}

	public void getAllStudents() {

		logger.info("\n=========== Method 1: Basic Lazy Loading Criteria API =============");
		try (Session session = SessionFactoryUtil.getSession()) {
			// By using criteria api
			Criteria criteria = session.createCriteria(Student.class);
			List<Student> studentList = criteria.list();
			logger.info("\nFound {} students (lazy loading)", studentList.size());
			studentList.forEach(student -> logger.info("lazy loaded student: {}", student));
		} catch (Exception e) {
			logger.error("\nError during lazy loading with Criteria API", e);
		}

		logger.info("\n=========== Method 2: Eager Loading with JOIN FETCH Using Criteria API =============");
		try (Session session = SessionFactoryUtil.getSession()) {
			Criteria criteria = session.createCriteria(Student.class);
			@SuppressWarnings("unchecked")
			List<Student> studentList = criteria.setFetchMode("courses", FetchMode.JOIN)
					.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY).list();
			logger.info("Found {} students (Eager loading)", studentList.size());
			studentList.forEach(student -> logger.info("Eager loaded student: {}", student));
		} catch (Exception e) {
			logger.error("Error during eager loading with Criteria API", e);
		}

		logger.info("\n=========== Method 1: Basic Lazy Loading Using HQL =============");
		try (Session session = SessionFactoryUtil.getSession()) {
			// By default lazy loading using createQuery
			List<Student> studentList = session.createQuery("from Student", Student.class).list();
			logger.info("Found {} students (Lazy loading)", studentList.size());
			studentList.forEach(student -> logger.info("Lazy loading student:{}", student));
		} catch (Exception e) {
			logger.error("Error during lazy loading with HQL", e);
		}

		logger.info("\n=========== Method 2: Eager Loading with JOIN FETCH Using HQL=============");
		try (Session session = SessionFactoryUtil.getSession()) {
			// Simplifying createQuery to eager Loading
			List<Student> studentList = session
					.createQuery("select distinct s from Student s left join fetch s.courses", Student.class).list();
			logger.info("Found {} students (Eager loading)", studentList.size());
			for (Student student : studentList) {
				logger.info("Eager loaded student: {}", student);
			}

		} catch (Exception e) {
			logger.error("Error during eager loading with HQL", e);
		}
	}

	public void getByName(String nameInput) {
		try (Session session = SessionFactoryUtil.getSession()) {
			@SuppressWarnings("deprecation")
			Criteria byNameCriteria = session.createCriteria(Student.class);
			byNameCriteria.add(Restrictions.eq("name", nameInput));// Alice
			byNameCriteria.setFetchMode("courses", FetchMode.JOIN);// Eager Loading
			byNameCriteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);

			@SuppressWarnings("unchecked")
			List<Student> studentList = byNameCriteria.list();

			logger.info("Student Named {} : is {} found", nameInput, studentList.size());
			if (studentList.isEmpty()) {
				logger.info("No student found with name: {}", nameInput);
			} else {
				studentList.forEach(student -> logger.info("Student details: {}", student));
			}

		} catch (HibernateException e) {
			logger.error("Error while fetching student by name '{}':{}", nameInput, e.getMessage(), e);
		} catch (Exception e) {
			logger.error("Unexpected error occured while fetching student by name '{}':{}", nameInput, e.getMessage(),
					e);
		}
	}

	public void getByEmail(String emailPattern) {
		try (Session session = SessionFactoryUtil.getSession()) {
			@SuppressWarnings("deprecation")
			Criteria byEmailCriteria = session.createCriteria(Student.class);
			byEmailCriteria.add(Restrictions.like("email", emailPattern, MatchMode.END));
			byEmailCriteria.setFetchMode("courses", FetchMode.JOIN);
			byEmailCriteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			@SuppressWarnings("unchecked")
			List<Student> studentList = byEmailCriteria.list();
			logger.info("Matched User {}", studentList.size());
			studentList.forEach(student -> logger.info("Student Match pattern: {}", student));

		}
	}

//Id greater than 3
	public void getStudentGreater(Long input) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Criteria idGCriteria = session.createCriteria(Student.class);
			idGCriteria.add(Restrictions.gt("id", input));
			idGCriteria.setFetchMode("courses", FetchMode.JOIN);
			idGCriteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			@SuppressWarnings("unchecked")
			List<Student> studentList = idGCriteria.list();
			logger.info("Student greater than 3 are{}", studentList.size());
			studentList.forEach(student -> logger.info("Student id greater than 3: {}", student));

		}
	}

	public void getStudentBetweenIds(Long start, Long end) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Criteria betweenIdCriteria = session.createCriteria(Student.class);
			betweenIdCriteria.add(Restrictions.between("id", start, end));
			betweenIdCriteria.setFetchMode("courses", FetchMode.JOIN);
			betweenIdCriteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			List<Student> studentList = betweenIdCriteria.list();
			logger.info("Student id between {} -{} size:{}", start, end, studentList.size());
			studentList.forEach(student -> logger.info("Student id between {}-{}: {}", start, end, student));
		}
	}

	public void getSpecificName(List<String> nameList) {
		try (Session session = SessionFactoryUtil.getSession()) {
			Criteria specifCriteria = session.createCriteria(Student.class);
			specifCriteria.add(Restrictions.in("name", nameList));
			List<Student> studentList = specifCriteria.list();
			logger.info("name list size:{}", studentList.size());
			studentList.forEach(System.out::println);
		}
	}

	public void getStudentNameStartWith() {
		try (Session session = SessionFactoryUtil.getSession()) {
			Criteria startCriteria = session.createCriteria(Student.class);
			startCriteria.add(Restrictions.like("name", "A%"));
			@SuppressWarnings("unchecked")
			List<Student> list = startCriteria.list();
			list.forEach(System.out::println);
		}
	}

}
