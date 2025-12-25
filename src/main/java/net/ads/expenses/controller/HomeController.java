package net.ads.expenses.controller;

import net.ads.expenses.model.Expense;
import net.ads.expenses.service.ExpenseService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    private final ExpenseService service;

    public HomeController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("expenses", new Expense());
        return "index";
    }

    @PostMapping("/add")
    public String addExpense(@ModelAttribute Expense expense) {
        service.saveExpense(expense);
        return "redirect:/";
    }

    @GetMapping("/daily")
    public String daily(@RequestParam String date, Model model) {
        model.addAttribute("summary",
                service.daily(LocalDate.parse(date)));
        model.addAttribute("title", "Daily Summary");
        return "Details";
    }

    @GetMapping("/monthly")
    public String monthly(@RequestParam int month,
                          @RequestParam int year,
                          Model model) {
        model.addAttribute("summary",
                service.monthly(month, year));
        model.addAttribute("title", "Monthly Summary");
        return "Details";
    }

    @GetMapping("/yearly")
    public String yearly(@RequestParam int year, Model model) {
        model.addAttribute("summary",
                service.yearly(year));
        model.addAttribute("title", "Yearly Summary");
        return "Details";
    }

    // Show form to update a product
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable("id") Long id, Model model) {
        Products products = productService.getProductsById(id);
        model.addAttribute("products", products);
        model.addAttribute("category", categoryService.getAllCategory());
        return "update-product";
    }

    // Delete an product
    @GetMapping("/deleteProducts/{id}")
    public String deleteProducts(@PathVariable("id") long id) {
        this.productService.deleteProductsById(id);
        return "redirect:/product";
    }

    //Pagination and Sorting
    @GetMapping("/page/{pageNo}")

    public String findPaginated(@PathVariable(value = "pageNo") int pageNo, @RequestParam("sortField") String sortField,
                                @RequestParam("sortDir") String sortDir, Model model) {

        int pageSize = 5;

        Page<Expense> page = ExpenseService.findPaginated(pageNo, pageSize, sortField, sortDir);
        List<ExpenseService> listExpenses = page.getContent();

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("listProducts", listExpenses);

        return "Details";
    }
}
