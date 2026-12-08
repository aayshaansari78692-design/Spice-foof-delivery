
package com.spiceroute;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Find customer orders using mobile number
    List<Order> findByMobileOrderByOrderDateDesc(String mobile);

}
