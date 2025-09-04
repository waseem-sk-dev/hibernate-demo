package com.hibernate.hibernate_demo.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String name;

	@Column(nullable = false, unique = true, length = 180)
	private String email;

	// Many-to-Many Relationship with Course
//	@ManyToMany(fetch = FetchType.EAGER)
	@ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "student_course", joinColumns = @JoinColumn(name = "student_id"), inverseJoinColumns = @JoinColumn(name = "course_id"))
	private Set<Course> courses = new HashSet<>();

	public Student() {
	}

	public Student(String name, String email) {
		this.name = name;
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public Set<Course> getCourses() {
		return courses;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void addCourse(Course course) {
		this.courses.add(course);
		course.getStudents().add(this);
	}

	@Override
	public String toString() {
		// Check if courses collection is initialized to avoid triggering lazy loading
		String coursesInfo = "courses=";
		if (courses instanceof org.hibernate.collection.spi.PersistentCollection) {
			org.hibernate.collection.spi.PersistentCollection pc = (org.hibernate.collection.spi.PersistentCollection) courses;
			if (pc.wasInitialized()) {
				coursesInfo += courses.size();
			} else {
				coursesInfo += "LAZY";
			}
		} else {
			coursesInfo += (courses != null ? courses.size() : 0);
		}

		return "Student{id=" + id + ", name='" + name + "', email='" + email + "', " + coursesInfo + "}";
	}
}
