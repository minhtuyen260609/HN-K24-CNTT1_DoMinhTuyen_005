package com.example.hnk24cntt1_dominhtuyen_005.controller;


import com.example.hnk24cntt1_dominhtuyen_005.model.Hotwheel;
import com.example.hnk24cntt1_dominhtuyen_005.repository.IHotwheelRepository;
import com.example.hnk24cntt1_dominhtuyen_005.service.HotwheelService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HotwheelController {
    @Autowired
    private final IHotwheelRepository repo;

    public HotwheelController(IHotwheelRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("list", repo.findAll());
        return "list";
    }
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("hotwheel", new Hotwheel());
        return "add";
    }
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("hotwheel", new Hotwheel());
        return "form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute("hotwheel") Hotwheel h) {

        repo.save(h);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Long id) {
        model.addAttribute("hotwheel", repo.findById(id).orElse(null));
        return "form";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
