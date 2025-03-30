package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.repositories.CustomerRepository;
import be.kdg.evalebike.repositories.EBikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final EBikeRepository ebikeRepository;

    public CustomerService(CustomerRepository customerRepository, EBikeRepository ebikeRepository) {
        this.customerRepository = customerRepository;
        this.ebikeRepository = ebikeRepository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public Optional<List<Customer>> getCustomersByName(String nameSearch) {
        return customerRepository.findCustomersByFirstNameOrLastNameContainingIgnoreCase(nameSearch, nameSearch);
    }

//    public Customer updateCustomer(Long id, Customer updatedCustomer) {
//        return customerRepository.findById(id).map(customer -> {
//            customer.setName(updatedCustomer.getName());
//            customer.setEmail(updatedCustomer.getEmail());
//            customer.setPhone(updatedCustomer.getPhone());
//            return customerRepository.save(customer);
//        }).orElseThrow(() -> new RuntimeException("Customer not found"));
//    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public List<Ebike> getBikesFromACustomer(Long userId) {
        return ebikeRepository.findByCustomer_UserId(userId);
    }
}
