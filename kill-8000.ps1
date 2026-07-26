$connections = Get-NetTCPConnection -LocalPort 8000 -ErrorAction SilentlyContinue
$pids = $connections | Select-Object -ExpandProperty OwningProcess -Unique
foreach ($id in $pids) {
    Stop-Process -Id $id -Force -ErrorAction SilentlyContinue
    Write-Host "Killed process $id"
}
Write-Host "Done"
