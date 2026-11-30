
package com.expensetracker.controller;

import com.expensetracker.entity.Transaction;
import com.expensetracker.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute(
                "transactions", service.getAllTransactions());

        model.addAttribute(
                "totalIncome", service.getTotalIncome());

        model.addAttribute(
                "totalExpense", service.getTotalExpense());

        model.addAttribute(
                "balance", service.getBalance());

        return "dashboard";
    }

    @GetMapping("/transactions/new")
    public String showAddForm(Model model) {

        model.addAttribute("transaction", new Transaction());
        model.addAttribute("formAction", "/transactions");

        return "transaction-form";
    }

    @PostMapping("/transactions")
    public String addTransaction(
            @Valid @ModelAttribute Transaction transaction,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/transactions");
            return "transaction-form";
        }

        service.addTransaction(transaction);

        return "redirect:/";
    }

    @GetMapping("/transactions/{id}/edit")
    public String showEditForm(
            @PathVariable Long id, Model model) {

        Transaction transaction =
                service.getTransactionById(id);

        if (transaction == null) {
            return "redirect:/";
        }

        model.addAttribute("transaction", transaction);
        model.addAttribute(
                "formAction", "/transactions/" + id);

        return "transaction-form";
    }

    @PostMapping("/transactions/{id}")
    public String updateTransaction(
            @PathVariable Long id,
            @Valid @ModelAttribute Transaction transaction,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute(
                    "formAction", "/transactions/" + id);

            return "transaction-form";
        }

        service.updateTransaction(id, transaction);

        return "redirect:/";
    }

    @PostMapping("/transactions/{id}/delete")
    public String deleteTransaction(@PathVariable Long id) {

        service.deleteTransaction(id);

        return "redirect:/";
    }
}
