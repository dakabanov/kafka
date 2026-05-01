#!/usr/bin/env bash
set -euo pipefail

TOPIC_NAME="${1:-internals.events}"
PARTITIONS="${2:-3}"
REPLICATION_FACTOR="${3:-1}"
KAFKA_TOPICS_CMD="${KAFKA_TOPICS_CMD:-/opt/kafka/bin/kafka-topics.sh}"

#Create topics with different partition counts
  for i in {1..3}; do
    docker compose exec kafka "${KAFKA_TOPICS_CMD}" \
      --bootstrap-server localhost:9092 \
      --create \
      --if-not-exists \
      --topic "internals.events.${i}" \
      --partitions "${i}" \
      --replication-factor "${REPLICATION_FACTOR}"
  done

  for i in {1..3}; do
    docker compose exec kafka "${KAFKA_TOPICS_CMD}" \
      --bootstrap-server localhost:9092 \
      --describe \
      --topic "internals.events.${i}"
  done
