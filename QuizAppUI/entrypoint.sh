#!/bin/sh

# Default values if not provided via environment variables
export API_URL=${API_URL:-"/api"}
export WEBSOCKET_URL=${WEBSOCKET_URL:-""}

# Use envsubst to replace variables in config.json
# The template is the file with placeholders, and it will be replaced in-place in the web root
# Since Angular's assets are copied to /usr/share/nginx/html/assets in the Dockerfile

# Special handling for WEBSOCKET_URL if it's empty to allow relative protocol-based URL in JS if needed,
# but here we'll just let envsubst do its thing.
# If WEBSOCKET_URL is empty, we might want to default it to something or handle it in the app.

envsubst '$API_URL $WEBSOCKET_URL' < /usr/share/nginx/html/assets/config.json > /usr/share/nginx/html/assets/config.json.tmp && mv /usr/share/nginx/html/assets/config.json.tmp /usr/share/nginx/html/assets/config.json

# Execute the main command (nginx)
exec "$@"
