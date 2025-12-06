#!/bin/bash

DELETE_LAST_IMAGE=true

if [ "$DELETE_LAST_IMAGE" = true ]; then
  docker rmi cc-business-logic
fi

docker build -t cc-business-logic .
