package com.fnkcode.fnkworkers.workers.dummy;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("gym_worker")
@Slf4j
@Component
public class GymWorker extends AbstractWorker {

    private static final String WORKER_NAME = "GYM WORKER";

    public GymWorker() {
        super(WORKER_NAME);
    }

    @Override
    protected void doWork() {
        System.out.println("Let s gym bro!!!!");
    }
}
