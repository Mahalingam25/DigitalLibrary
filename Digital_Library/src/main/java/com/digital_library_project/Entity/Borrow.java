package com.digital_library_project.Entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Borrow")
public class Borrow {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int borrow_id;
	@ManyToOne
	private Books book;
	@ManyToOne
	private User user;
	private Date returndate;
	private Date borrowdate;
	public Borrow() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Borrow(int borrow_id, Books book, User user, Date returndate, Date borrowdate) {
		super();
		this.borrow_id = borrow_id;
		this.book = book;
		this.user = user;
		this.returndate = returndate;
		this.borrowdate = borrowdate;
	}
	public int getBorrow_id() {
		return borrow_id;
	}
	public void setBorrow_id(int borrow_id) {
		this.borrow_id = borrow_id;
	}
	public Books getBook() {
		return book;
	}
	public void setBook(Books book) {
		this.book = book;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Date getReturndate() {
		return returndate;
	}
	public void setReturndate(Date returndate) {
		this.returndate = returndate;
	}
	public Date getBorrowdate() {
		return borrowdate;
	}
	public void setBorrowdate(Date borrowdate) {
		this.borrowdate = borrowdate;
	}
	@Override
	public String toString() {
		return "Borrow [borrow_id=" + borrow_id + ", book=" + book + ", user=" + user + ", returndate=" + returndate
				+ ", borrowdate=" + borrowdate + "]";
	}
	
	
	
	

}
