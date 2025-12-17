package com.wise.apiproxy.dao;

import com.wise.apiproxy.entity.WiseMemberPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WisememberpaymentnotificationDao extends JpaRepository<WiseMemberPayment,Long> {
}
