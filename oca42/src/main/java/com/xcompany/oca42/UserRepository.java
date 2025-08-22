package com.xcompany.oca42;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    //data manuplation - eslinde 2repository yazmaliyiq amma extende eliyirik deye lazik deyil


}

