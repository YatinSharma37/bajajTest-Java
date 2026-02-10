$ErrorActionPreference = "Stop"

$mavenVersion = "3.9.6"
$mavenUrl = "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$mavenVersion/apache-maven-$mavenVersion-bin.zip"
$mavenZip = "d:\Bajaj\maven.zip"
$mavenDirName = "apache-maven-$mavenVersion"
$mavenDirPath = "d:\Bajaj\$mavenDirName"
$mavenBin = "$mavenDirPath\bin"

Write-Host "Checking for Maven..."
if (-not (Test-Path "$mavenBin\mvn.cmd")) {
    Write-Host "Maven not found. Downloading Maven $mavenVersion..."
    Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip
    
    Write-Host "Extracting Maven..."
    Expand-Archive -Path $mavenZip -DestinationPath "d:\Bajaj" -Force
    
    Remove-Item $mavenZip
    Write-Host "Maven installed to $mavenDirPath"
} else {
    Write-Host "Maven found at $mavenDirPath"
}

# Add Maven to local PATH for this session
$env:PATH = "$mavenBin;$env:PATH"

Write-Host "Verifying Maven version..."
mvn -version

Write-Host "Starting Spring Boot Application..."
Write-Host "Note: This may take a while to download dependencies on the first run."
mvn spring-boot:run
