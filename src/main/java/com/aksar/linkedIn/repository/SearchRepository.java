package com.aksar.linkedIn.repository;

import com.aksar.linkedIn.model.User;

import java.util.List;

public interface SearchRepository {
    List<User> findByText(String text);
}
