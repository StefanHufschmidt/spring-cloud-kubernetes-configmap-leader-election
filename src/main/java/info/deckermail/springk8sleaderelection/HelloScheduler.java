package info.deckermail.springk8sleaderelection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class HelloScheduler {

    private final Logger log = LoggerFactory.getLogger(HelloScheduler.class);

    private final ManagerContext managerContext;

    public HelloScheduler(ManagerContext managerContext) {
        this.managerContext = managerContext;
    }

    @Scheduled(fixedRate = 10_000)
    public void scheduler() {
        if (managerContext.isLeader()) {
            log.info("Hello from the leader!");
        } else {
            log.info("Hello from a follower.");
        }
    }
}
