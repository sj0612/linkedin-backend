package com.aksar.linkedIn.repository;

import com.aksar.linkedIn.model.User;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class SearchRepositoryImpl implements SearchRepository{

    @Autowired
    MongoClient client;

    @Autowired
    MongoConverter converter;

    public List<User> findByText(String keyword){
        final List<User> users = new ArrayList<>();

        MongoDatabase database = client.getDatabase("LinkedInDB");
        MongoCollection<Document> collection = database.getCollection("LinkedIn");

        AggregateIterable<Document> result = collection.aggregate(Arrays.asList(
                new Document("$search",
                        new Document("text",
                                new Document("query", keyword)
                                        .append("path", Arrays.asList(
                                                "name",
                                                "experience.companyName",
                                                "experience.role",
                                                "education.collegeName",
                                                "education.degree"
                                        ))
                        )
                ),
                new Document("$limit", 5)
        ));

        result.forEach(doc -> users.add(converter.read(User.class,doc)));
        return users;
    }
}
