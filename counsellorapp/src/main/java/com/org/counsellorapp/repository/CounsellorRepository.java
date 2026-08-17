package com.org.counsellorapp.repository;

import com.org.counsellorapp.entity.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CounsellorRepository extends JpaRepository<Counsellor, Integer> {

    // select * from counsellor_tbl where email=? and pwd=?
    public Optional<Counsellor> findByCounsellorEmailAndCounsellorPwd(String counsellorEmail, String counsellorPwd);

}

