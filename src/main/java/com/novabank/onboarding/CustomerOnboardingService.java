package com.novabank.onboarding;
class CustomerOnboardingService {
    private final KycClient kyc; private final CustomerRepository repository; private final AppLogger log;
    CustomerOnboardingService(KycClient kyc, CustomerRepository repository, AppLogger log) { this.kyc = kyc; this.repository = repository; this.log = log; }
    Customer onboard(OnboardingRequest request) {
        if (!kyc.isVerified(request)) throw new IllegalArgumentException("KYC verification failed");
        log.info("KYC approved customer_id=" + request.customerId());
        Customer customer = new Customer(request.customerId(), request.fullName(), "ACC-44321");
        repository.save(customer); return customer;
    }
}
