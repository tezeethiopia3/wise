package com.wise.apiproxy.dao;

import com.wise.apiproxy.entity.WiseMemberCustomerAccountInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberCustomerAccountInfoDao extends JpaRepository<WiseMemberCustomerAccountInfo,Long> {
    @Query("SELECT u FROM WiseMemberCustomerAccountInfo u where u.authstat=?1 and u.notificationstatus=?2")
    List<WiseMemberCustomerAccountInfo> findByNotificationstat(String authstat, String notificationstat);
}
