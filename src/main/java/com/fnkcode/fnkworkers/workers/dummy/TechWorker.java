package com.fnkcode.fnkworkers.workers.dummy;


import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("tech_worker")
@Slf4j
@Component
public class TechWorker extends AbstractWorker {

    private static final String WORKER_NAME = "TECH WORKER";

    public TechWorker() {
        super(WORKER_NAME);
    }

    @Override
    protected void doWork() {
        log.info("Let s vibe coding bro!!!");
    }
}
