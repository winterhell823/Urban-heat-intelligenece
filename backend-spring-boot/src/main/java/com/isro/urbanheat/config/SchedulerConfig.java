package com.isro.urbanheat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class SchedulerConfig{
    // Scheduling is enabled here; actual jobs live in the scheduler package.

}