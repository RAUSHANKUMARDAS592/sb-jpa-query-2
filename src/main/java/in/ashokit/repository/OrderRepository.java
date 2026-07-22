package in.ashokit.repository;

import in.ashokit.modal.Order;
import in.ashokit.modal.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

// select the orders between two days

    @Query(value="SELECT o FROM Order o WHERE o.orderDate BETWEEN ?1 AND ?2", nativeQuery=false)
    List<Order> fetchOrdersBetweenDates(LocalDate startDate, LocalDate endDate);

//select the orders with status delevered or csncled
//    @Query(value = "SELECT * FROM ORDERS WHERE STATUS =? or STATUS=?", nativeQuery = true)
//    List<Order> getOrdersWithStatus(OrderStatus status1, OrderStatus status2);

    @Query(value = "SELECT * FROM ORDERS WHERE STATUS =? or STATUS=?", nativeQuery = true)
    List<Order> getOrdersWithStatus(String status1, String status2);
}
