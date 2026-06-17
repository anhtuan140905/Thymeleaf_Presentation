package edu.fu.controller;

import edu.fu.dao.DepartmentDao;
import edu.fu.dto.JobRequest;
import edu.fu.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;
    private final DepartmentDao departmentDao;

    @GetMapping("/job_management")
    public String manageJobs(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("jobs", jobService.searchByTitle(keyword));
        model.addAttribute("departments", departmentDao.findAll());
        model.addAttribute("keyword", keyword);
        return "jobs/job_management";
    }

    @PostMapping("/create")
    public String createJob(@ModelAttribute JobRequest job) {
        jobService.createJob(job);
        return "redirect:/jobs/job_management";
    }

    @PostMapping("/update/{id}")
    public String updateJob(@PathVariable Long id, @ModelAttribute JobRequest job) {
        jobService.updateJob(id, job);
        return "redirect:/jobs/job_management";
    }

    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.delete(id);
        return "redirect:/jobs/job_management";
    }
}