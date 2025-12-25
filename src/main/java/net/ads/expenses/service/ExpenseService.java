package net.ads.expenses.service;

import net.ads.expenses.model.Expense;
import net.ads.expenses.repository.ExpencesRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpencesRepository repository;

    public ExpenseService(ExpencesRepository repository) {
        this.repository = repository;
    }

    public void saveExpense(Expense expense) {
        repository.save(expense);
    }

    public Map<String, Double> daily(LocalDate date) {
        return convert(repository.dailySummary(date));
    }

    public Map<String, Double> monthly(int month, int year) {
        return convert(repository.monthlySummary(month, year));
    }

    public Map<String, Double> yearly(int year) {
        return convert(repository.yearlySummary(year));
    }

    private Map<String, Double> convert(List<Object[]> data) {
        Map<String, Double> map = new HashMap<>();
        for (Object[] row : data) {
            map.put((String) row[0], (Double) row[1]);
        }
        return map;
    }
}
