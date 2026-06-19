package com.example.JobPost.reporsitory;

import com.example.JobPost.model.Post;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class JobFilterRepoImple implements JobFilterRepository {

    @Autowired
    MongoClient client ;
    @Autowired
    MongoConverter mongoConverter;

    @Override
    public List<Post> findBySkills(List<String> skills) {
        MongoDatabase mongoDatabase=client.getDatabase("MongoDB");
        MongoCollection<Document> mongoCollection=mongoDatabase.getCollection("JobPost");
        final List<Post> posts=new ArrayList<>();
        AggregateIterable<Document> list = mongoCollection.aggregate((Arrays.asList(new Document("$search",
                new Document("text",
                        new Document("query", skills)
                                .append("path", "skillsRequired")
                )))));

        list.forEach(doc->posts.add(mongoConverter.read(Post.class,doc)));

        return posts;

    }

    @Override
    public List<Post> findByJobExperience(int exp) {

        MongoDatabase mongoDatabase=client.getDatabase("MongoDB");
        MongoCollection<Document> mongoCollection=mongoDatabase.getCollection("JobPost");
        List<Post> posts=new ArrayList<>();

        AggregateIterable<Document> list =mongoCollection.aggregate( Arrays.asList(new Document("$search",
                new Document("text",
                        new Document("query", exp)
                                .append("path", "experience")))));

        list.forEach(doc->posts.add(mongoConverter.read(Post.class,doc)));
        return posts;
    }


    @Override
    public List<Post> findByJobTitle(String title) {
        MongoDatabase mongoDatabase=client.getDatabase("MongoDB");
        MongoCollection<Document> mongoCollection=mongoDatabase.getCollection("JobPost");
        List<Post> posts=new ArrayList<>();

        AggregateIterable<Document> list =mongoCollection.aggregate( Arrays.asList(new Document("$search",
                new Document("text",
                        new Document("query", title)
                                .append("path", "jobTitle")))));

        list.forEach(doc->posts.add(mongoConverter.read(Post.class,doc)));
        return posts;
    }
}
