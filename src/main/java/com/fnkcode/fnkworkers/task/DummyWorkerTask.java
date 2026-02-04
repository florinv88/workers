package com.fnkcode.fnkworkers.task;

import com.fnkcode.fnkworkers.workers.dummy.AbstractWorker;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DummyWorkerTask {

    private final AbstractWorker abstractWorker;

    @Scheduled(initialDelayString = "1000", fixedDelayString = "8000")
    public void execute() {
        abstractWorker.startWorker();
    }
}
