# Spring k8s Leader Election
Small demo for Spring Boot leader election within Kubernetes for scheduled jobs.

_Note: I tried this with Docker Desktop Kubernetes. Therefore, the k8s configuration
might differ in a real cluster._

# Build
Requirements:
 - JDK 25
 - Maven
 - Docker

```shell
./mvnw spring-boot:build-image -Dspring-boot.build-image.imageName=deckermail/demo-leader
```

# Deploy
Requirements:
 - A running Kubernetes cluster
 - kubectl configured to access the cluster

```
kubectl apply -f k8s/
```

# Test curls
Get status from pod:
```shell
curl http://localhost:8080/hello
```

Revoke leadership from pod:
```shell
curl -X PUT http://localhost:8080/revoke-leadership
```
_Note: The pod needs to be leader to revoke leadership._

