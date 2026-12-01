package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * UserRepository.java
 *
 * Accounts, used now to give seeded reviews an author. Login will add an email
 * lookup here when it lands.
 */
public interface UserRepository extends JpaRepository<UserAccount, Integer> {
}
