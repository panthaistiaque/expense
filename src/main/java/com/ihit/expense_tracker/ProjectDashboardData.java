package com.ihit.expense_tracker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ProjectDashboardData(
        String projectName,
        int month,
        int year,
        Kpis kpis,
        List<DailySpend> dailySpend,
        List<CategorySpend> categoryBreakdown,
        List<RecentExpense> recentExpenses) {

    public record Kpis(
            BigDecimal todaySpend,
            BigDecimal yesterdaySpend,
            BigDecimal todayChangePercent,
            BigDecimal selectedMonthSpend,
            BigDecimal previousMonthSpend,
            BigDecimal selectedMonthChangePercent,
            BigDecimal totalSpend,
            long totalEntries,
            long previousMonthEntries,
            BigDecimal entryChangePercent,
            LocalDate firstExpenseDate,
            LocalDate lastExpenseDate) {
    }

    public record DailySpend(LocalDate date, BigDecimal amount, boolean currentDay) {
    }

    public record CategorySpend(String category, BigDecimal amount, BigDecimal percentage) {
    }

    public record RecentExpense(
            Long id,
            String project,
            LocalDate date,
            String particulars,
            String category,
            String subcategory,
            String addedBy,
            String profileImageUrl,
            BigDecimal amount) {
    }
}
