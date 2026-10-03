$ErrorActionPreference = 'Stop'

$projectRoot = $PSScriptRoot
$buildDirectory = Join-Path ([IO.Path]::GetTempPath()) ('scanner-parser-tests-' + [guid]::NewGuid().ToString('N'))

try {
    New-Item -ItemType Directory -Force -Path $buildDirectory | Out-Null
    $mainSources = Get-ChildItem -LiteralPath (Join-Path $projectRoot 'src\main\java\scannerparser') -Filter '*.java'
    $testSources = Get-ChildItem -LiteralPath (Join-Path $projectRoot 'src\test\java\ScannerUndParser') -Filter '*.java'
    $sources = @($mainSources.FullName) + @($testSources.FullName)

    javac -encoding UTF-8 -d $buildDirectory $sources
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

    java -ea -cp $buildDirectory ScannerUndParser.ScannerParserSmokeTest
    exit $LASTEXITCODE
}
finally {
    if (Test-Path -LiteralPath $buildDirectory) {
        Remove-Item -LiteralPath $buildDirectory -Recurse -Force
    }
}
