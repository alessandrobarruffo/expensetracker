package com.abar.expensetracker.controller;

import com.abar.expensetracker.dto.request.ExpenseDto;
import com.abar.expensetracker.dto.request.ExpenseFilter;
import com.abar.expensetracker.dto.request.PageDto;
import com.abar.expensetracker.service.ExpenseService;
import com.abar.expensetracker.validation.OnCreate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Expense API", description = "Endpoints for managing user expenses")
@RestController
@RequestMapping(path = "/api/expense")
@AllArgsConstructor
public class ExpenseController {

  private ExpenseService expenseService;

  @Operation(summary = "Create an expense", description = "Saves a new expense record.")
  @ApiResponse(responseCode = "201", description = "Expense created successfully")
  @PostMapping("")
  @ResponseStatus(HttpStatus.CREATED)
  public void saveExpense(@Validated(OnCreate.class) @RequestBody ExpenseDto expenseDto) {
    expenseService.save(expenseDto);
  }

  @Operation(
      summary = "Get expenses",
      description = "Retrieves a paginated list of expenses with optional filtering.")
  @ApiResponse(
      responseCode = "200",
      description = "Paginated list of expenses retrieved successfully")
  @GetMapping
  public ResponseEntity<PageDto<ExpenseDto>> getExpenses(
      @ParameterObject ExpenseFilter filter, @ParameterObject Pageable pageable) {
    return ResponseEntity.ok(expenseService.getAll(filter, pageable));
  }
}
