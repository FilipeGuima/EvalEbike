package be.kdg.evalebike.services;


import be.kdg.evalebike.domain.Role;
import be.kdg.evalebike.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import be.kdg.evalebike.controllers.api.dtos.CustomerBikeDTO;
import be.kdg.evalebike.controllers.api.dtos.CustomerDisplayDto;
import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.repositories.CustomerRepository;
import be.kdg.evalebike.repositories.EBikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public CustomerService(CustomerRepository customerRepository, BCryptPasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Customer createCustomer(Customer customer, Role role) {

        String encodedPassword = passwordEncoder.encode(customer.getPassword());
        customer.setPassword(encodedPassword);
        return customerRepository.save(customer);

    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public Optional<Customer> getCustomerWithEbikesById(Long id) {
        return customerRepository.findByIdWithEbikes(id);
    }

    public Optional<Customer> getCustomerWithEbikesAndModelById(Long id) {
        return customerRepository.findByIdWithEbikesAndEbikeModel(id);
    }

    public Optional<List<Customer>> getCustomersByNameByTechnicianId(Long technicianId, String name) {
        return customerRepository.findAllCustomersByNameByTechnicianId(technicianId, name);
    }

    public List<CustomerBikeDTO> getCustomerWithEbikesByIdByCustomer(Long userId) {
        return customerRepository.findByIdWithEbikesByCustomer(userId);
    }

    public List<CustomerDisplayDto> findAllCustomersById(Long workshopId) {
        return customerRepository.findAllByWorkshopId(workshopId);
    }

    public long countAllCustomers() {
        return customerRepository.countAllCustomersById();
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

    @Transactional
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }



}
