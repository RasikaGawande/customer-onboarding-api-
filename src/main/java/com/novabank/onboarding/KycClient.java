package com.novabank.onboarding;
class KycClient { boolean isVerified(OnboardingRequest request) { return request.taxId().startsWith("IN-"); } }
