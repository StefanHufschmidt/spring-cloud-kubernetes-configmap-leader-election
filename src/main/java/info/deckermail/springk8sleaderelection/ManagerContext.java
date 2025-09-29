package info.deckermail.springk8sleaderelection;

import org.springframework.context.annotation.Configuration;
import org.springframework.integration.leader.Context;

@Configuration
public class ManagerContext {

    private Context context;

    public void setContext(Context context) {
        this.context = context;
    }

    public boolean isLeader() {
        return context != null && context.isLeader();
    }

    public boolean revokeLeadership() {
        if (context != null) {
            context.yield();
            context = null;
            return true;
        }
        return false;
    }
}
