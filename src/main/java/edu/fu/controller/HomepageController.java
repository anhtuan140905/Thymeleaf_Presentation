package edu.fu.controller;

import edu.fu.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomepageController {
    private final JobService jobService;

    @GetMapping("/")
    public String homepage(Model model) {
        model.addAttribute("jobs", jobService.findAllJobs());
        return "homepage/home";
    }
}
