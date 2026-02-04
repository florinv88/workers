package com.fnkcode.fnkworkers.workers.dummy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractWorker {

    private final String workerName;

    public AbstractWorker(String workerName) {
        this.workerName = workerName;
    }

    public void startWorker() {
        log.info("Started worker with name {}", this.workerName);
        try {
            doWork();
        } catch (Exception e) {
            log.info("Exception occurred during worker " + this.workerName, e);
        } finally {
            log.info("Finished worker with name {}", this.workerName);
        }
    }

    protected abstract void doWork();

}
