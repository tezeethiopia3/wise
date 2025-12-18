package com.wise.apiproxy.dao;

import com.wise.apiproxy.entity.WiseMemberCustomerAccountInfo;
import com.wise.apiproxy.entity.WiseMemberScreenReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WiseMemberScreenReqDao extends JpaRepository<WiseMemberScreenReq,String> {
    @Query("SELECT u FROM WiseMemberScreenReq u WHERE u.authStatFlag  = ?1 AND u.notificationStat = ?2")
    List<WiseMemberScreenReq> findByNotificationstat(String authStat, String notificationStat);


}
