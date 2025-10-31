package com.expensetracker.Expense.Tracker.repos;

import com.expensetracker.Expense.Tracker.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserInfo, String> {

    Optional<UserInfo> findByUsername(String username);

}
