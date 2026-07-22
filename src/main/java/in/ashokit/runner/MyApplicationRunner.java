package in.ashokit.runner;

import in.ashokit.modal.Order;
import in.ashokit.modal.OrderStatus;
import in.ashokit.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class MyApplicationRunner implements ApplicationRunner {

    @Autowired
    OrderRepository repo;

    @Override
    public void run(ApplicationArguments ags) throws Exception{
//        getOrdersBetweenDate();
        readOrdersWithStatus();
    }
    private void readOrdersWithStatus(){
        List<Order> orderWithStatus = repo.getOrdersWithStatus(OrderStatus.PENDING.name(), OrderStatus.PLACED.name());
        orderWithStatus.forEach(System.out::println);
    }
    private void getOrdersBetweenDate(){
        LocalDate startDate = LocalDate.of(2026,07,13);
        LocalDate endDate = LocalDate.of(2026,07,15);
        List<Order> orderList = repo.fetchOrdersBetweenDates(startDate, endDate);
        orderList.forEach(System.out::println);
    }
}
