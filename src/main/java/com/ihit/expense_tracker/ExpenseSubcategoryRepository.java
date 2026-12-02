package com.ihit.expense_tracker;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExpenseSubcategoryRepository extends JpaRepository<ExpenseSubcategory, Long> {
    List<ExpenseSubcategory> findByOwnerSubjectOrderByCategoryNameAscNameAsc(String ownerSubject);
    List<ExpenseSubcategory> findByOwnerSubjectAndCategoryNameIgnoreCaseOrderByNameAsc(
            String ownerSubject, String categoryName);
    boolean existsByOwnerSubjectAndCategoryNameIgnoreCaseAndNameIgnoreCase(
            String ownerSubject, String categoryName, String name);
    void deleteByOwnerSubjectAndCategoryNameIgnoreCase(String ownerSubject, String categoryName);
}
