package com.busagency.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.busagency.entity.Bus;
import com.busagency.service.BusService;

@Controller
@RequestMapping("/bus")
public class BusController {

    @Autowired
    private BusService busService;

    /* ========================
       1. Show Bus List Page
       ======================== */
    @GetMapping("/list")
    public String listBuses(Model model) {
        model.addAttribute("buses", busService.getAllBuses());
        return "bus-list"; // bus-list.jsp
    }

    /* ========================
       2. Show Add Bus Form
       ======================== */
    @GetMapping("/add")
    public String showAddBusForm(Model model) {
        model.addAttribute("bus", new Bus());
        return "bus-form"; // bus-form.jsp
    }

    /* ========================
       3. Save New Bus
       ======================== */
    @PostMapping("/save")
    public String saveBus(Bus bus, RedirectAttributes redirectAttributes) {
        busService.saveBus(bus);
        redirectAttributes.addFlashAttribute("successMsg", "Bus added successfully");
        return "redirect:/bus/list";
    }

    /* ========================
       4. Show Update Bus Form
       ======================== */
    @GetMapping("/edit/{id}")
    public String showEditBusForm(@PathVariable Long id, Model model) {
        Bus bus = busService.getBusById(id);
        model.addAttribute("bus", bus);
        return "bus-form"; // same form for add & edit
    }

    /* ========================
       5. Update Existing Bus
       ======================== */
    @PostMapping("/update/{id}")
    public String updateBus(@PathVariable Long id,
                            @ModelAttribute("bus") Bus bus) {
        busService.updateBus(id, bus);
        return "redirect:/bus/list";
    }

    /* ========================
       6. Delete Bus
       ======================== */
    @GetMapping("/delete/{id}")
    public String deleteBus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        busService.deleteBus(id);
        redirectAttributes.addFlashAttribute("successMsg", "Bus deleted successfully");
        return "redirect:/bus/list";
    }
}
