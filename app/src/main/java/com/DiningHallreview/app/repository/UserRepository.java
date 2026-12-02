package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * UserRepository.java
 *
 * Accounts, used to give seeded reviews an author. There is no sign-in, so
 * there is no lookup by email yet.
 */
public interface UserRepository extends JpaRepository<UserAccount, Integer> {
}
