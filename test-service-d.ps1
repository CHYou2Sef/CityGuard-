# Test script for gRPC Dispatch Service
# This script provides information on how to test the gRPC service

Write-Host "=== gRPC Dispatch Service Test ===" -ForegroundColor Green
Write-Host ""
Write-Host "The gRPC service is running on port 9094" -ForegroundColor Cyan
Write-Host ""
Write-Host "Service Details:" -ForegroundColor Yellow
Write-Host "  - Service Name: com.cityguard.grpc.DispatchService"
Write-Host "  - Port: 9094"
Write-Host "  - Reflection: Enabled"
Write-Host ""

Write-Host "Testing Options:" -ForegroundColor Yellow
Write-Host ""
Write-Host "1. Using grpcurl (recommended):" -ForegroundColor Cyan
Write-Host "   Install: choco install grpcurl"
Write-Host "   List services: grpcurl -plaintext localhost:9094 list"
Write-Host '   Call method: grpcurl -plaintext -d "{\"incidentId\": \"INC-001\", \"unitType\": \"POLICE\", \"location\": \"123 Main St\"}" localhost:9094 com.cityguard.grpc.DispatchService/DispatchUnit'
Write-Host ""

Write-Host "2. Using BloomRPC (GUI tool):" -ForegroundColor Cyan
Write-Host "   Download from: https://github.com/bloomrpc/bloomrpc"
Write-Host "   Import the proto file: backend/service-grpc-dispatch/src/main/proto/dispatch.proto"
Write-Host "   Connect to: localhost:9094"
Write-Host ""

Write-Host "3. Check if service is running:" -ForegroundColor Cyan
$port = 9094
$connection = Test-NetConnection -ComputerName localhost -Port $port -WarningAction SilentlyContinue
if ($connection.TcpTestSucceeded) {
    Write-Host "   Service is listening on port $port" -ForegroundColor Green
}
else {
    Write-Host "   Service is NOT listening on port $port" -ForegroundColor Red
}
Write-Host ""

Write-Host "Service Proto Definition:" -ForegroundColor Yellow
Write-Host "  service DispatchService"
Write-Host "    rpc DispatchUnit (DispatchRequest) returns (DispatchResponse)"
Write-Host ""
Write-Host "  message DispatchRequest"
Write-Host "    string incidentId"
Write-Host "    string unitType (POLICE, FIRE, AMBULANCE)"
Write-Host "    string location"
Write-Host ""
Write-Host "  message DispatchResponse"
Write-Host "    string dispatchId"
Write-Host "    string status (DISPATCHED, PENDING, FAILED)"
Write-Host "    string eta"
Write-Host ""
