package com.alessandromelo.controller;

import com.alessandromelo.entity.Customer;
import com.alessandromelo.entity.Product;
import com.alessandromelo.enums.ProductCategory;
import com.alessandromelo.repository.ProductRepository;
import com.alessandromelo.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WithMockUser(roles = "ADMIN")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@Transactional
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductService productService;


    @Test
    void getAll_existingProducts_returns200WithList() throws Exception {
        //Arrange
        this.productRepository.save(new Product(null, "Quazar Ice", "Oboticário", ProductCategory.FRAGRANCE, new BigDecimal("180.90"), 3, List.of()));
        this.productRepository.save(new Product(null, "Todo Dia", "Natura", ProductCategory.CREAM, new BigDecimal("60.00"), 5, List.of()));

        //Act
        //Assert
        this.mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("Quazar Ice", "Todo Dia")))
                .andExpect(jsonPath("$[*].stock", containsInAnyOrder(3, 5)));
    }

    @Test
    void getById_existingProduct_returns200WithAProduct() throws Exception {
        //Arrange
        Product savedProduct = this.productRepository.save(new Product(null, "Quazar Ice", "Oboticário", ProductCategory.FRAGRANCE, new BigDecimal("180.90"), 3, List.of()));

        //Act
        //Assert
        this.mockMvc.perform(get("/products/{productId}", savedProduct.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Quazar Ice"))
                .andExpect(jsonPath("$.brand").value("Oboticário"))
                .andExpect(jsonPath("$.productCategory").value("FRAGRANCE"))
                .andExpect(jsonPath("$.price").value(180.90D))
                .andExpect(jsonPath("$.stock").value(3));
    }

    @Test
    void getById_productDoesNotExist_returns404() throws Exception {
        //Arrange
        //Act
        //Assert
        this.mockMvc.perform(get("/products/{productId}", 99999999999L)) //id de um produto q n existe
                .andExpect(status().isNotFound());
    }

    @Test
    void getById_invalidIdProvided_returns422() throws Exception {
        //Arrange
        //Act
        //Assert
        this.mockMvc.perform(get("/products/{productId}", "abcd")) //id inválido
                .andExpect(status().isUnprocessableEntity());
    }
}