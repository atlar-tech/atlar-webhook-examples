FROM docker.io/library/golang:1.27.5-alpine@sha256:5f45016684b61f62471a0fb44e9f5db16a4583df2cd2897c8e601123415c124d AS build
WORKDIR /src
COPY . .
RUN CGO_ENABLED=0 go build ./main.go

FROM scratch
COPY --from=build /src/main /main
ENTRYPOINT ["/main"]
