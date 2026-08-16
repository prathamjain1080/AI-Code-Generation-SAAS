package com.projects.lovable_clone.service;

import com.projects.lovable_clone.dto.subscription.PlanLimitResponse;
import com.projects.lovable_clone.dto.subscription.UsageTodayResponse;


public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId);

}
