#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

# Execute psql inside the PostgreSQL container
docker exec -i postgresdb psql -U localdbuser -d localdb -a -f - < ./data.sql
