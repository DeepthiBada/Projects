#!/bin/bash

set -euo pipefail

APP_NAME="lawsongl"
APP_DIR="/opt/${APP_NAME}"
LOG_DIR="/var/log/${APP_NAME}"
SERVICE_FILE="/etc/systemd/system/${APP_NAME}.service"
APP_JAR="${APP_DIR}/lawsongl-app.jar"

echo "Preparing ${APP_NAME} deployment..."

# Create a dedicated application user
if ! id "${APP_NAME}" &>/dev/null; then
    useradd --system --user-group \
        --home-dir "${APP_DIR}" \
        --shell /sbin/nologin \
        "${APP_NAME}"
fi

# Create application directories
install -d -o "${APP_NAME}" -g "${APP_NAME}" -m 0750 "${APP_DIR}"
install -d -o "${APP_NAME}" -g "${APP_NAME}" -m 0750 "${LOG_DIR}"

# Verify deployment artifact
if [[ ! -f "${APP_JAR}" ]]; then
    echo "ERROR: Application JAR not found: ${APP_JAR}"
    exit 1
fi

# Set application ownership
chown "${APP_NAME}:${APP_NAME}" "${APP_JAR}"
chmod 0640 "${APP_JAR}"

# Verify systemd service file
if [[ ! -f "${SERVICE_FILE}" ]]; then
    echo "ERROR: systemd service file not found: ${SERVICE_FILE}"
    exit 1
fi

# Reload systemd and enable application at boot
systemctl daemon-reload
systemctl enable "${APP_NAME}"

echo "${APP_NAME} installation completed successfully."