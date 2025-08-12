package dev.sambathreasmey.customer.features.customer;

import dev.sambathreasmey.customer.features.customer.dto.CreateCustomerRequest;
import dev.sambathreasmey.customer.features.customer.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);

    List<CustomerResponse> getCustomers();

    //List<CustomerResponse> getCustomersByProvider(String providerId);

}
