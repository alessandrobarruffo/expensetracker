package com.abar.expensetracker.service;

import com.abar.expensetracker.dto.request.ExpenseDto;
import com.abar.expensetracker.dto.request.ExpenseFilter;
import com.abar.expensetracker.dto.request.PageDto;
import org.springframework.data.domain.Pageable;

public interface ExpenseService {
   void save(ExpenseDto expense);

   PageDto<ExpenseDto> getAll(ExpenseFilter filter, Pageable pageable);
}
