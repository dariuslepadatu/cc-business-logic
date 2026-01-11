#!/bin/bash
set -euo pipefail

IMAGE_NAME="cc-business-logic"
NAMESPACE="cc"
DELETE_LAST_IMAGE=true

if [ "${DELETE_LAST_IMAGE}" = true ]; then
  echo "Deleting last ${IMAGE_NAME} image (if exists)"
  docker rmi -f "${IMAGE_NAME}" 2>/dev/null || true
fi

echo "Building image ${IMAGE_NAME}"
docker build -t "${IMAGE_NAME}" .

echo "Ensuring namespace ${NAMESPACE}"
kubectl create namespace "${NAMESPACE}" 2>/dev/null || true

echo "Updating ConfigMap ${IMAGE_NAME}-config from .env"
kubectl create configmap "${IMAGE_NAME}-config" --from-env-file=.env \
  -n "${NAMESPACE}" -o yaml --dry-run=client | kubectl apply -f -

echo "Deploying cc-business-logic"
kubectl apply -f k8s/cc-business-logic-deploy.yaml
kubectl apply -f k8s/cc-business-logic-svc.yaml

if kubectl get crd servicemonitors.monitoring.coreos.com >/dev/null 2>&1; then
  echo "Applying ServiceMonitor"
  kubectl apply -f k8s/cc-business-logic-servicemonitor.yaml
else
  echo "Skipping ServiceMonitor (CRD servicemonitors.monitoring.coreos.com not installed)"
fi

echo "Waiting for rollout"
kubectl rollout status deploy/cc-business-logic -n "${NAMESPACE}"

echo "Done."
