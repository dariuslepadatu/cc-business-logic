#!/bin/bash

IMAGE_NAME=cc-business-logic
DELETE_LAST_IMAGE=true
NAMESPACE=cc


if [ "$DELETE_LAST_IMAGE" = true ]; then
  echo "Deleting last $IMAGE_NAME image"
  docker rmi $IMAGE_NAME
fi

echo "Building image $IMAGE_NAME"

docker build -t $IMAGE_NAME .

echo "Creating namespace $NAMESPACE if it doesn't exist"

kubectl create namespace $NAMESPACE 2> /dev/null

echo "Updating configmap $IMAGE_NAME-config"

kubectl create configmap $IMAGE_NAME-config --from-env-file=.env \
  -n $NAMESPACE -o yaml --dry-run=client | kubectl apply -f -

echo "Deploying cc-business-logic"
kubectl apply -f k8s/cc-business-logic-deploy.yaml
kubectl apply -f k8s/cc-business-logic-svc.yaml



