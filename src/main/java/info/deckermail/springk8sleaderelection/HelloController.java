package info.deckermail.springk8sleaderelection;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ManagerContext managerContext;

    public HelloController(ManagerContext managerContext) {
        this.managerContext = managerContext;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World! From " + (managerContext.isLeader() ? "the leader!" : "a follower.");
    }

    @PutMapping("/revoke-leadership")
    public ResponseEntity<String> revokeLeadership() {
        if (managerContext.revokeLeadership()) {
            return ResponseEntity.ok("Successfully revoked leadership");
        }
        return ResponseEntity.badRequest().body("No leadership to revoke");
    }
}
