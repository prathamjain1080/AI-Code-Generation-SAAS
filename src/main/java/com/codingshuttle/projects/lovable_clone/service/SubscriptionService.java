package com.codingshuttle.projects.lovable_clone.service;

import com.codingshuttle.projects.lovable_clone.dto.subscription.SubscriptionRespose;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;


public interface SubscriptionService {
    SubscriptionRespose getCurrentSubscription(Long userId);


}
