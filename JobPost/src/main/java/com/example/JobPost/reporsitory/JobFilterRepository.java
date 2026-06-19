package com.example.JobPost.reporsitory;

import com.example.JobPost.model.Post;

import java.util.List;

public interface JobFilterRepository {
    List<Post> findBySkills(List<String> skills);
    List<Post> findByJobExperience(int exp);
    List<Post> findByJobTitle(String title);

}
