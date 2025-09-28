package com.ananto.lil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.ananto.lil.data.dao.ServiceDao;
import com.ananto.lil.data.entity.Service;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        ServiceDao serviceDao = new ServiceDao();
        List<Service> services = serviceDao.getAll();
        System.out.println("*** SERVICES ***");
        System.out.println("\n*** GET_ALL ***");
        services.forEach(System.out::println);

        Optional<Service> service = serviceDao.getOne(services.get(0).getServiceId());
        System.out.println("\n*** GET_ONE ***\n" + service.get());
        // service.ifPresent(System.out::println);
        Service newService = new Service();
        newService.setName("FooBarBaz" + System.currentTimeMillis());
        newService.setPrice(new BigDecimal(123.45));
        newService = serviceDao.create(newService);
        System.out.println("\n*** CREATE ***\n" + newService);
    }
}
