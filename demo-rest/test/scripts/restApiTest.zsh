#!/bin/zsh

# Stop the script if any command fails
set -e

API_URL="http://localhost:8080/api"

echo "--- 1. Simple GET Request ---"
# -s: Silent mode (hides progress bar)

curl -i -u user:ef677544-fa72-479d-bb3c-cbbee58b0975 -X GET http://localhost:8080/customers -c cookies.txt


echo "\n"