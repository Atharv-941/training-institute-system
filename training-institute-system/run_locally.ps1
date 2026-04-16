# Run Locally Script for Training Institute System

# Copy Frontend to API Gateway Static Resources (to ensure latest changes are picked up)
Write-Host "Syncing Frontend to API Gateway..."
$gatewayStatic = "api-gateway/src/main/resources/static"
if (Test-Path $gatewayStatic) {
    Remove-Item $gatewayStatic -Recurse -Force
}
New-Item -ItemType Directory -Force -Path $gatewayStatic | Out-Null
Copy-Item "frontend/*" -Destination $gatewayStatic -Recurse -Force

Write-Host "Building project..."
mvn clean package -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "Build failed." -ForegroundColor Red
    exit
}

Write-Host "Starting Services..."

$services = @(
    "api-gateway",
    "auth-service",
    "course-service",
    "scheduling-service",
    "enrollment-service",
    "timetable-service"
)

foreach ($service in $services) {
    Write-Host "Starting $service..."
    $jarPath = Resolve-Path "$service/target/*.jar"
    Start-Process java -ArgumentList "-jar", "$jarPath" -WindowStyle Normal
}

Write-Host "All services started in background windows."
Write-Host "Waiting 15 seconds for services to initialize..."
Start-Sleep -Seconds 15

Write-Host "System is running!"
Write-Host "Access the App here: http://localhost:8080/login.html"
