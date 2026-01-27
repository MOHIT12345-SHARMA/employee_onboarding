package com.emp.employee_onboarding.repository;

import com.emp.employee_onboarding.model.RefreshToken;
import com.emp.employee_onboarding.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.*;

public interface RefereshTokenRepository extends JpaRepository {

    // FIND
    Optional<RefreshToken> findByToken(String token);
    Optional<RefreshToken> findByUser(User user);

    // EXISTS
    boolean existsByToken(String token);

    // DELETE
    void deleteByUser(User user);
    void deleteByToken(String token);
    void deleteByExpiryDateBefore(Instant now);

    // COUNT
    long countByUser(User user);

    //  Find expired refresh tokens
    @Query("SELECT r FROM RefreshToken r WHERE r.expiryDate < :now")
    List<RefreshToken> findAllExpiredTokens(@Param("now") Instant now);


    //  Get refresh token by user id
    @Query("SELECT r FROM RefreshToken r WHERE r.user.id = :userId")
    Optional<RefreshToken> findByUserId(@Param("userId") Long userId);

    //  delete expired tokens
    @Query(
            value = "DELETE FROM refresh_token WHERE expiry_date < ?1",
            nativeQuery = true
    )
    void deleteExpiredTokensNative(Instant now);

    // fetch all tokens for a user
    @Query(
            value = "SELECT * FROM refresh_token WHERE user_id = ?1",
            nativeQuery = true
    )
    List<RefreshToken> findAllByUserIdNative(Long userId);
}
