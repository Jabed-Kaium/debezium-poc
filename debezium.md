## Connector Management


### Create/Update Connector
```bash
curl -X POST -H "Content-Type: application/json" \
     --data @order-service-config.json \
     http://localhost:8083/connectors

```

### List All Connectors
```bash
curl http://localhost:8083/connectors
```

### Check Connector Status
```bash
curl http://localhost:8083/connectors/order-service-connector/status
```

### Restart Connector
```bash
curl -X POST http://localhost:8083/connectors/order-service-connector/restart
```

### Delete Connector
```bash
curl -X DELETE http://localhost:8083/connectors/order-service-connector
```