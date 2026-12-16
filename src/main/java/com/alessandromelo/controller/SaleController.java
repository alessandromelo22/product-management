package com.alessandromelo.controller;

import com.alessandromelo.dto.sale.SalePatchDateRequestDto;
import com.alessandromelo.dto.sale.SaleRequestDto;
import com.alessandromelo.dto.sale.SaleResponseDto;
import com.alessandromelo.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Sale", description = "Operations focused on sales management.")
@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }


//GET
    @Operation(
            summary = "Search all sales",
            description = "Returns all registered sales.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sales successfully returned.")
    })
    @GetMapping
    public ResponseEntity<List<SaleResponseDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(this.saleService.getAll());
    }

//GET
    @Operation(
            summary = "Search for a sale by ID",
            description = "Returns a registered sale by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sale successfully returned."),
            @ApiResponse(responseCode = "404", description = "Sale not found."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided.")
    })
    @GetMapping("/{saleId}")
    public ResponseEntity<SaleResponseDto> getById(@PathVariable Long saleId){
        return ResponseEntity.status(HttpStatus.OK).body(this.saleService.getById(saleId));
    }

//GET
    @Operation(
            summary = "Search for all sales by sale date",
            description = "Returns a registered sales by sale date.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sales successfully returned."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type.")
    })
    @GetMapping("/sale-date")
    public ResponseEntity<List<SaleResponseDto>> getBySaleDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                                                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end){

        return ResponseEntity.status(HttpStatus.OK).body(this.saleService.getBySaleDate(start, end));
    }

//POST
    @Operation(
            summary = "Register a new sale",
            description = "Register a new sale in the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sale successfully registered."),
            @ApiResponse(responseCode = "404", description = "Customer not found."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type.")
    })
    @PostMapping
    public ResponseEntity<SaleResponseDto> create(@Valid @RequestBody SaleRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.saleService.create(requestDto));
   }

//PATCH
    @Operation(
            summary = "Update a sale date",
            description = "Updates a sale already registered in the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sale date successfully updated."),
            @ApiResponse(responseCode = "404", description = "Sale not found."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided."),
            @ApiResponse(responseCode = "422", description = "Business rule error or input data with an invalid type")
    })
    @PatchMapping("/{saleId}/sale-date")
    public ResponseEntity<SaleResponseDto> updateSaleDate(@PathVariable Long saleId, @Valid @RequestBody SalePatchDateRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.OK).body(this.saleService.updateSaleDate(saleId, requestDto));
    }

//PATCH
    @Operation(
            summary = "Cancel a sale",
            description = "Changes the sale status to canceled")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sale successfully canceled."),
            @ApiResponse(responseCode = "404", description = "Sale not found."),
            @ApiResponse(responseCode = "422", description = "Invalid ID provided.")
    })
    @PatchMapping("/{saleId}/cancel")
    public ResponseEntity<Void> cancelSale(@PathVariable Long saleId){
        this.saleService.cancelSale(saleId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
