package com.mphasis.springjdbcapp.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mphasis.springjdbcapp.model.Product;

@Repository("productDAO")
public class ProductDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public int save(Product product) {

		String query = "insert into products(id,name,price,quantity) values(?,?,?,?)";
		return jdbcTemplate.update(query, product.getId(), product.getName(), product.getPrice(),
				product.getQuantity());
	}

	public Product findById(int id) {

		String query = "select * from products where id = ?";
		return jdbcTemplate.queryForObject(query, new BeanPropertyRowMapper<Product>(Product.class), id);
	}

	public List<Product> findAll() {

		String query = "select * from products";
		return jdbcTemplate.query(query, new BeanPropertyRowMapper<Product>(Product.class));

	}

	public int update(Product product) {

		String query = "update products set name=? , price= ? , quantity= ? where id = ?";
		return jdbcTemplate.update(query, product.getName(), product.getPrice(), product.getQuantity(),
				product.getId());
	}

	public int delete(int id) {

		String query = "delete from products where id = ?";
		return jdbcTemplate.update(query, id);

	}

	public Product findByName(String name) {

		String query = "select * from products where name = ?";
		return jdbcTemplate.queryForObject(query, new BeanPropertyRowMapper<Product>(Product.class),  name );
	}

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

}
