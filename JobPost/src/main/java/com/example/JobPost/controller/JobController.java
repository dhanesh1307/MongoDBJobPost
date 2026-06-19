package com.example.JobPost.controller;

import com.example.JobPost.model.Post;
import com.example.JobPost.reporsitory.JobFilterRepoImple;
import com.example.JobPost.reporsitory.JobFilterRepository;
import com.example.JobPost.reporsitory.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {

    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private JobFilterRepository jobFilterRepository;

    @PostMapping("/createjob")
    public String createJobPost(@RequestBody Post post)
    {
        jobRepository.save(post);
        return "successfully registered";
    }

    @GetMapping("/available")
    public List<Post> getAllJob()
    {
        return jobRepository.findAll();
    }

    @GetMapping("/byskill/{skills}")
    public List<Post> getbySkill(@PathVariable List<String> skills)
    {
        return jobFilterRepository.findBySkills(skills);
    }
    @GetMapping("/byTitle/{title}")
    public List<Post> getbyTitle(@PathVariable String title)
    {
        return jobFilterRepository.findByJobTitle(title);
    }

    @GetMapping("/byexp/{experience}")
    public List<Post> getbyExp(@PathVariable int experience)
    {
        return jobFilterRepository.findByJobExperience(experience);
    }
}
