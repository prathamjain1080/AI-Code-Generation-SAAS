package com.projects.lovable_clone.service;

import com.projects.lovable_clone.dto.subscription.PlanLimitResponse;
import com.projects.lovable_clone.dto.subscription.UsageTodayResponse;


public interface UsageService {
    void recordTokenUsage(Long userId, int actualTokens);
    void checkDailyTokenUsage();

}
