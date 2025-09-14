#!/bin/bash

# ==============================
# Configuration (edit as needed)
# ==============================
NAMESPACE="my-namespace"
RELEASE_NAME="my-app"
HELM_CHART_PATH="./helm-chart"

# ==============================
# Minikube Setup
# ==============================
echo "🚀 Starting Minikube..."
minikube start --memory=4096 --cpus=2

echo "🔧 Enabling ingress..."
minikube addons enable ingress

# ==============================
# Kubernetes Resources
# ==============================
echo "📂 Creating namespace: $NAMESPACE"
kubectl create namespace $NAMESPACE || echo "✅ Namespace already exists"

echo "📂 Applying manifests..."
# Add your manifests here (replace with actual files)
kubectl apply -f namespace.yaml -n $NAMESPACE
kubectl apply -f deployment.yaml -n $NAMESPACE
kubectl apply -f service.yaml -n $NAMESPACE
# kubectl apply -f ingress.yaml -n $NAMESPACE   # uncomment if you have ingress

# ==============================
# Helm Deployment
# ==============================
echo "📦 Installing/Upgrading Helm chart..."
helm upgrade --install $RELEASE_NAME $HELM_CHART_PATH -n $NAMESPACE

# ==============================
# Post-Setup Info
# ==============================
echo "✅ Setup complete!"
echo "ℹ️ To check pods: kubectl get pods -n $NAMESPACE"
echo "ℹ️ To check services: kubectl get svc -n $NAMESPACE"
