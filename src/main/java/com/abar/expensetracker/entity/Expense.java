package com.abar.expensetracker.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(
    name = "expense",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "category_id"}))
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Expense {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "price", nullable = false, precision = 19, scale = 2)
  @NonNull
  private BigDecimal price;

  @Column(name = "expense_date", nullable = false)
  @NonNull
  private LocalDate expenseDate;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "category_id", referencedColumnName = "id")
  private Category category;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", referencedColumnName = "id")
  private User user;
}
