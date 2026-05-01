# Kafka Internals Learning Roadmap

Use this roadmap while running the local Docker stack.

## Phase 1: Broker basics

- [ ] Create topics with different partition counts
- [ ] Produce records with and without keys
- [ ] Observe partition assignment behavior
- [ ] Inspect offsets in a consumer group

## Phase 2: Durability and replication

- [ ] Explore ISR (in-sync replicas) concepts
- [ ] Change `acks` and producer retries
- [ ] Simulate broker restart and inspect recovery

## Phase 3: Consumer groups and rebalancing

- [ ] Run multiple consumers in same group
- [ ] Add and remove consumers to force rebalance
- [ ] Compare `earliest` vs `latest` offset reset

## Phase 4: Storage internals

- [ ] Inspect segment files in broker data directory
- [ ] Tune retention settings and observe cleanup
- [ ] Trigger log compaction with keyed records

## Suggested exercises

1. Create `orders` topic with 6 partitions and send records keyed by `customer_id`.
2. Run two consumer instances and inspect partition ownership.
3. Stop consumer instance, restart, and verify committed offsets.
