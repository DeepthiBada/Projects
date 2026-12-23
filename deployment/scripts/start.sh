#!/bin/bash

set -euo pipefail

APP_NAME="lawsongl"

echo "Starting ${APP_NAME} application..."

systemctl start "${APP_NAME}"

echo "${APP_NAME} application started successfully."