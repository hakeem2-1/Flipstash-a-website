package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductEntity {
	@Id
	private Integer prodid;
	private String prodname;
	private int prodamount;
	private String prodavail;
	public int getProdid() {
		return prodid;
	}
	public void setProdid(int prodid) {
		this.prodid = prodid;
	}
	public String getProdname() {
		return prodname;
	}
	public void setProdname(String prodname) {
		this.prodname = prodname;
	}
	public int getProdamount() {
		return prodamount;
	}
	public void setProdamount(int prodamount) {
		this.prodamount = prodamount;
	}
	public String getProdavail() {
		return prodavail;
	}
	public void setProdavail(String prodavail) {
		this.prodavail = prodavail;
	}
	public ProductEntity(int prodid, String prodname, int prodamount, String prodavail) {
		super();
		this.prodid = prodid;
		this.prodname = prodname;
		this.prodamount = prodamount;
		this.prodavail = prodavail;
	}
	public ProductEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

}
