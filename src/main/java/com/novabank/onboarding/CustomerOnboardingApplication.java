package com.novabank.onboarding;

import java.nio.file.Files;
import java.nio.file.Path;

public class CustomerOnboardingApplication {
    public static void main(String[] args) throws Exception {
        AppLogger log = new AppLogger("customer-onboarding-api", "onboarding-101");
        CustomerRepository customers = new CustomerRepository();
        CustomerOnboardingService service = new CustomerOnboardingService(new KycClient(), customers, log);
        Customer customer = service.onboard(new OnboardingRequest("CUST-7821", "Asha Rao", "IN-ABCDE1234F"));
        log.info("Customer profile created customer_id=" + customer.id() + " account_id=" + customer.accountId());
        Files.createDirectories(Path.of("logs"));
        Files.writeString(Path.of("logs/customer-onboarding-api.log"), log.entries());
        System.out.print(log.entries());
    }
}
