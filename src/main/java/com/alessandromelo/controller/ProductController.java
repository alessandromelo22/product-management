package com.alessandromelo.controller;

import com.alessandromelo.dto.product.ProductEntryToStockRequestDto;
import com.alessandromelo.dto.product.ProductRequestDto;
import com.alessandromelo.dto.product.ProductResponseDto;
import com.alessandromelo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Product", description = "Operations focused on products management.")
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

//GET
    @Operation(
            summary = "Search all products",
            description = "Returns all registered products.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Products successfully returned.")
    })
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.getAll());
    }

//GET
    @Operation(
            summary = "Search for a product by ID",
            description = "Returns a registered product by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product successfully returned."),
            @ApiResponse(responseCode = "404", description = "Product not found."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided.")

    })
    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Long productId){
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.getById(productId));
    }

//POST
    @Operation(
            summary = "Register a new product",
            description = "Register a new product in the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Product successfully registered."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type.")
    })
    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@RequestBody @Valid ProductRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.create(requestDto));
    }

//PUT
    @Operation(
            summary = "Update a product",
            description = "Updates a product already registered in the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product successfully updated."),
            @ApiResponse(responseCode = "404", description = "Customer not found."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type.")
    })
    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Long productId, @RequestBody @Valid ProductRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.update(productId, requestDto));
    }

//PATCH:
    @Operation(
            summary = "Update a product stock",
            description = "Adds product entries to stoke")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product stoke successfully updated."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type."),
    })
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<ProductResponseDto> addEntryToStock(@PathVariable Long productId, @Valid @RequestBody ProductEntryToStockRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.addEntryToStock(productId, requestDto));
    }

//DELETE
    @Operation(
            summary = "Delete a product",
            description = "Delete a product already registered in the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product successfully updated."),
            @ApiResponse(responseCode = "404", description = "Product not found."),
            @ApiResponse(responseCode = "409", description = "Deletion not performed - Product is linked to another entity."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided.")

    })
    @DeleteMapping("/{productId}")//204
    public ResponseEntity<Void> deleteById(@PathVariable Long productId){
        this.productService.deleteById(productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
