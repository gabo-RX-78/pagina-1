package cl.duoc.ms_cuatomer_bff.service;

import cl.duoc.ms_cuatomer_bff.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service

public class CustomerService {
    public List<Customer> getCustomers(){
        System.out.println("hola");
        List<Customer> customerList = new ArrayList<>();
        Customer customer1 = new Customer(1,"1-1","juan 1");
        Customer customer2 = new Customer(1,"1-1","juan 2");
        Customer customer3 = new Customer(1,"1-1","juan 3");

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        return customerList;
    }
}
