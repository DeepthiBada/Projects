#!/bin/bash

set -euo pipefail

APP_NAME="lawsongl"
HEALTH_URL="http://localhost:8080/actuator/health"
MAX_ATTEMPTS=30
SLEEP_INTERVAL=5

echo "checking {APP_NAME} application health..."

for attempt in $(seq 1 "${MAX_ATTEMPTS}"); do
	if curl --silent --fail "${HEALTH_URL}" > /dev/null; then
		echo "${APP_NAME} application is healthy."
		exit 0
	fi
	echo "Health check attempt ${attempt}/${MAX_ATTEMPTS} failed. Retrying..."
	sleep "${SLEEP_INTERVAL}"
done

echo "ERROR: ${APP_NAME} application failed health checks."
exit 1