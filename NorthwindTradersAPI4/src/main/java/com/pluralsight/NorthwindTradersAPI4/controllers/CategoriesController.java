package com.pluralsight.NorthwindTradersAPI4.controllers;


import com.pluralsight.NorthwindTradersAPI4.dao.impl.CategoryDao;
import com.pluralsight.NorthwindTradersAPI4.dao.interfaces.ICategoryDao;
import com.pluralsight.NorthwindTradersAPI4.models.Category;
import com.pluralsight.NorthwindTradersAPI4.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoriesController {
    private  ICategoryDao categoryDao;

    @Autowired
    public CategoriesController(ICategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryDao.getAll();
    }


    @GetMapping("/{categoryId}")
    public Category getCategoryById(@PathVariable int categoryId) {
        return categoryDao.getById(categoryId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category addCategory(@RequestBody Category category) {
        return categoryDao.insert(category);
    }

}
