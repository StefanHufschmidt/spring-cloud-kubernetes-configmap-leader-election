package info.deckermail.springk8sleaderelection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.integration.leader.event.OnGrantedEvent;
import org.springframework.integration.leader.event.OnRevokedEvent;
import org.springframework.stereotype.Service;

@Service
public class LeaderService {

    private final Logger log = LoggerFactory.getLogger(LeaderService.class);
    private final ManagerContext managerContext;

    public LeaderService(ManagerContext managerContext) {
        this.managerContext = managerContext;
    }

    @EventListener
    public void handleEvent(OnGrantedEvent event) {
        log.info("'{}' leadership granted", event.getRole());
        managerContext.setContext(event.getContext());
    }

    @EventListener
    public void handleEvent(OnRevokedEvent event) {
        log.info("'{}' leadership revoked", event.getRole());
        managerContext.setContext(null);
    }
}
