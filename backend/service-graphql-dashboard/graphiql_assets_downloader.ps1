$baseDir = "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-graphql-dashboard\src\main\resources\static\vendor\graphiql"

# Create directories
New-Item -ItemType Directory -Force -Path "$baseDir"
New-Item -ItemType Directory -Force -Path "$baseDir\css"
New-Item -ItemType Directory -Force -Path "$baseDir\js"

# Basic GraphiQL Assets (v3.0.6 which is stable and widely used, or newer if compatible)
# Using unpkg URLs as source
$files = @(
    @{ Url = "https://unpkg.com/react@18/umd/react.production.min.js"; Path = "$baseDir\js\react.production.min.js" },
    @{ Url = "https://unpkg.com/react-dom@18/umd/react-dom.production.min.js"; Path = "$baseDir\js\react-dom.production.min.js" },
    @{ Url = "https://unpkg.com/graphiql@3.0.6/graphiql.min.js"; Path = "$baseDir\js\graphiql.min.js" },
    @{ Url = "https://unpkg.com/graphiql@3.0.6/graphiql.min.css"; Path = "$baseDir\css\graphiql.min.css" },
    @{ Url = "https://unpkg.com/@graphiql/plugin-explorer@1.0.0/dist/graphiql-plugin-explorer.umd.js"; Path = "$baseDir\js\graphiql-plugin-explorer.umd.js" },
    @{ Url = "https://unpkg.com/@graphiql/plugin-explorer@1.0.0/dist/style.css"; Path = "$baseDir\css\graphiql-plugin-explorer.css" }
)

foreach ($file in $files) {
    Write-Host "Downloading $($file.Url)..."
    Invoke-WebRequest -Uri $file.Url -OutFile $file.Path
}

Write-Host "Download complete."
