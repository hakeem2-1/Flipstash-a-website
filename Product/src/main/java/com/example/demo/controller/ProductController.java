package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.ProductEntity;
import com.example.demo.entity.Sampleentity;
import com.example.demo.repository.ProductRepository;

@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")

@RestController
public class ProductController {
@Autowired
public ProductRepository repo;

@PostMapping("/createprod")
public String addproduct(@RequestBody ProductEntity pn) {
	try {
		repo.save(pn);
		return "created";
	}catch(Exception e) {
		e.printStackTrace();
	}
	return null;
}
//@PutMapping("/updateprod/{id}")
//public String updateproduct(@PathVariable int id,@RequestBody ProductEntity pn) {
//try {
//	pn.setProdid(id);
//	 repo.save(pn);
//	return "updated";
//}catch(Exception e){
//	e.printStackTrace();
//}
//return null;
//}
@PutMapping("/updateprod/{id}")
public String updateProduct(@PathVariable int id, @RequestBody ProductEntity pn) {
    try {
        // Fetch existing product
        ProductEntity existing = repo.findById(id).orElse(null);

        if (existing == null) {
            return "Product not found";
        }

        // Update only fields from request
        existing.setProdname(pn.getProdname());
        existing.setProdamount(pn.getProdamount());
        existing.setProdavail(pn.getProdavail());

        repo.save(existing);

        return "updated";
    } catch (Exception e) {
        e.printStackTrace();
    }
    return "error";
}
@GetMapping("/getprod")
public List <ProductEntity> getproduct(){
	try {
		return repo.findAll();
	}catch(Exception e) {
		e.printStackTrace();
	}
	return null;
}
@DeleteMapping("/delprod/{id}")
public String deletesample (@PathVariable int id){
	try {
		ProductEntity en = repo.getById(id);
		repo.delete(en);
		return "deleted";
	}catch(Exception e) {
		e.printStackTrace();
	}
	return null;
}
}
