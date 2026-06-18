package com.example.JobPost.reporsitory;

import com.example.JobPost.model.Post;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobRepository extends MongoRepository<Post, ObjectId> {
}
