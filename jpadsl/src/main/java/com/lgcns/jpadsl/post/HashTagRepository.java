package com.lgcns.jpadsl.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReplyRepository extends JpaRepository<Post, Long> {
    @Modifying
    @Query("delete from Post p where p.id = :id")
    int removeById(@Param("id") Long id);
}
