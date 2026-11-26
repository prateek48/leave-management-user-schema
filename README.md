# Leave Management — user-schema

The shared gRPC contract between **user-service** (server) and **leave-service** (client). It holds `user.proto` and builds a Java library, `com.leavemanagement:user-schema:0.1.0`, with the generated message classes and the `UserServiceGrpc` stub.

Neither service builds the proto itself. Both depend on this library through your **local Maven repository** (`~/.m2`), so you must publish it before building either service.

## Prerequisites

- JDK 17 (the Gradle toolchain is pinned to 17 and does not download it)
- Nothing else; the Gradle wrapper and `protoc` are downloaded automatically

## Build and publish

```bash
./gradlew publishToMavenLocal
```

Run this again whenever you change `src/main/proto/user.proto`, then rebuild both services.

## The contract

```protobuf
service UserService {
  rpc GetUser (GetUserRequest) returns (GetUserResponse);
}
message GetUserRequest  { string id = 1; }
message GetUserResponse { string id = 1; string name = 2; string email = 3; int32 total_leaves = 4; }
```

## Running the whole system

| Order | Repo | Command | Port |
| --- | --- | --- | --- |
| 1 | **user-schema** (this repo) | `./gradlew publishToMavenLocal` | — |
| 2 | [user-service](https://github.com/prateek48/leave-management-user-service) | `./gradlew bootRun` | 8080 (GraphQL), 9091 (gRPC) |
| 3 | [leave-service](https://github.com/prateek48/leave-management-leave-service) | `./gradlew bootRun` | 8081 |
| 4 | [gateway](https://github.com/prateek48/leave-management-gateway) | `npm start` | 4000 |
| 5 | [web](https://github.com/prateek48/leave-management-web) | `npm run dev` | 5173 |

See each repo's README for the environment variables it needs.
