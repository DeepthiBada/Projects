#!/bin/bash

set -euo pipefail

APP_NAME="lawsongl"

echo "Stopping ${APP_NAME} application..."

if systemctl is-active --quiet "${APP_NAME}"; then
	systemctl stop "${APP_NAME}"
	echo "${APP_NAME} application stopped successfully."
else
	echo "{APP_NAME} application is already stopped."
fi