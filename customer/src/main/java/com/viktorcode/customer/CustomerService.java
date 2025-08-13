package com.viktorcode.customer;

import com.viktorcode.clients.fraud.FraudCheckResponse;

import com.viktorcode.clients.fraud.FraudClient;
import com.viktorcode.clients.notification.NotificationClient;
import com.viktorcode.clients.notification.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final FraudClient fraudClient;
    private final NotificationClient notificationClient;
//    private final RestTemplate restTemplate;

    public void registerCustomer(CustomerRegistrationRequest request) {
        Customer customer = Customer.builder().
                firstName(request.firstName()).
                secondName(request.secondName()).
                email(request.email()).age(request.age()).build();

        // todo: проверить верна ли почта
        // todo: проверить занята ли почта
        customerRepository.saveAndFlush(customer);

        FraudCheckResponse fraudCheckResponse = fraudClient.isFraudster(customer.getId());

        if (fraudCheckResponse.isFraudster()) {
            throw new IllegalStateException("fraudster");
        }


        notificationClient.sendNotification(new NotificationRequest(customer.getId(),
                String.format("Hello %s", customer.getFirstName()),
                customer.getEmail()));
    }
}
