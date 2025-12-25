package net.ads.expenses.repository;

import net.ads.expenses.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ExpencesRepository extends JpaRepository<Expense, Long> {

    @Query("""
        SELECT e.category, SUM(e.amount)
        FROM Expense e
        WHERE e.expenseDate = :date
        GROUP BY e.category
    """)
    List<Object[]> dailySummary(LocalDate date);

    @Query("""
        SELECT e.category, SUM(e.amount)
        FROM Expense e
        WHERE MONTH(e.expenseDate) = :month
        AND YEAR(e.expenseDate) = :year
        GROUP BY e.category
    """)
    List<Object[]> monthlySummary(int month, int year);

    @Query("""
        SELECT e.category, SUM(e.amount)
        FROM Expense e
        WHERE YEAR(e.expenseDate) = :year
        GROUP BY e.category
    """)
    List<Object[]> yearlySummary(int year);
}
