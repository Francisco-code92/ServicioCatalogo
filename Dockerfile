## Build nativo
#FROM gradle:8.10-jdk21-alpine AS build
#WORKDIR /src
#COPY build.gradle settings.gradle ./
#COPY src ./src
#RUN gradle -Dquarkus.package.type=native quarkusBuild --no-daemon
#
## Run (scratch o distroless)
#FROM gcr.io/distroless/base-debian12
#WORKDIR /work
#COPY --from=build /src/build/*-runner /work/application
#EXPOSE 8081
#USER 1001
#ENTRYPOINT ["/work/application", "-Dquarkus.http.port=8081"]
