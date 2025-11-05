#!/bin/bash

echo "Testing Kafka Producer and Consumer..."
echo ""
echo "Creating a student (this will publish to Kafka):"
curl -X POST http://localhost:8085/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Kafka Test","email":"kafka@test.com","year":1}'
echo ""
echo ""
echo "Waiting 3 seconds for consumer to process..."
sleep 3
echo ""
echo "Recent application logs (should show 'Consumed:' message):"
tail -30 application.log | grep -E "(Consumed|CREATED|Kafka)" || echo "Check application.log for consumer output"
