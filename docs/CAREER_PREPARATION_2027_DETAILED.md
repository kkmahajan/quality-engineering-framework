# Detailed 2027 Engineering Career Preparation Plan

**Companion:** [2027 overview](./CAREER_PREPARATION_2027.md)  
**Targets:** Forward Deployed Engineer (FDE) and Staff Quality Engineer / Quality Architect  
**Period:** January–December 2027  
**Constraint:** Three study weekends per month, one rest weekend; six focused hours per study weekend.

## 1. Execution rules

This is a build-first plan. Every study weekend must end with a code change, test, experiment, diagram, architecture decision or documented learning outcome. Passive course consumption does not count as completion.

### Standard study weekend

| Slot | Duration | Work |
|---|---:|---|
| Saturday 07:00–10:30 | 3.5 h | Brief concept study, then implementation |
| Sunday 08:00–09:30 | 1.5 h | Focused exercise and tests |
| Sunday 18:00–19:00 | 1 h | Review, notes, README and commit |

Monthly capacity is 18 hours; annual planned technical study is approximately 216 hours. Weekend 4 remains rest. If work slips, reduce scope or move the task forward; do not routinely consume the rest weekend.

### Definition of done

- Code or an engineering artefact is committed.
- Tests or experiments have been run and results recorded.
- README or learning notes explain what changed and why.
- At least one design decision or trade-off is documented.
- Work is pushed to the learning branch.
- No credentials, tokens, secrets or customer data are committed.

### Tooling decisions

- Use Python as the primary language for LLM, RAG and agent work.
- Put model-provider calls behind a small interface; do not scatter provider-specific code throughout the application.
- Use PostgreSQL for relational persistence.
- Select one vector store for the first RAG implementation. Do not spend weeks comparing vendors.
- Use Docker early.
- Select one primary cloud, Azure or AWS, based on access and target job requirements. Do not attempt to learn both deeply in this plan.
- Pin dependency versions and record versions used. Follow current official SDK documentation because AI APIs change.
- Keep the first implementation small. Avoid multi-agent architecture unless a simpler workflow cannot meet the requirement.

## 2. Portfolio architecture

Build three connected projects, not unrelated tutorials.

### Project A — AI Engineering Assistant (January–April)

A Python application that accepts an engineering question or test-run identifier, retrieves relevant documentation and test evidence, invokes a small set of registered tools, returns structured findings with citations, requires approval for sensitive actions and records model/retrieval/tool/evaluation traces.

### Project B — Deployable Distributed Service (May–August)

A deployable service around the assistant and supporting workflows:
- Python API and/or Java Spring Boot service.
- PostgreSQL persistence.
- Kafka event processing.
- Docker-based local development.
- Cloud deployment and a minimal Kubernetes exercise.
- Health checks, metrics, logs, traces and failure recovery.

### Project C — AI Engineering Quality Platform (September–October)

Extend the existing quality-engineering framework repository:
- Ingest CI and test execution results.
- Store run metadata and test outcomes.
- Correlate failures to builds, changes and environments.
- Classify failure candidates with explainable evidence.
- Evaluate AI-generated summaries against a fixed dataset.
- Present release-risk signals with explicit limitations.

The projects may share libraries and infrastructure, but do not introduce distributed components solely to make the portfolio look complex.

---

## 3. Detailed monthly plan

## January — LLM application engineering

**Monthly outcome:** A reliable Python application that calls an LLM, validates structured output and invokes controlled tools.

### Weekend 1 — API and model fundamentals
**Learn:** messages and roles; system instructions; context windows and token budgets; sampling controls; authentication; timeouts; retries; rate limits.

**Build:** Create a Python project and virtual environment. Configure credentials through environment variables. Call one selected LLM API. Log request metadata, latency and token usage without logging secrets or sensitive prompt content.

**Evidence:** Working CLI, setup instructions and notes explaining token and latency observations.

### Weekend 2 — Structured outputs and prompt design
**Learn:** schema-constrained output; Pydantic validation; prompt versioning; separation of trusted instructions from user input; refusal and malformed-output handling.

**Build:** Define a FailureSummary schema with summary, suspected category, evidence, confidence and recommended next checks. Validate output before returning it. Add tests for missing and invalid fields. Compare two prompt versions on the same examples.

**Evidence:** Schema tests and prompt comparison. Do not treat a model-generated confidence field as a calibrated probability.

### Weekend 3 — Tool calling and resilient execution
**Learn:** tool schemas; model → tool call → application execution → tool result → model response; bounded retries; timeouts; idempotency; tool errors.

**Build:** Add two read-only tools: retrieve a test run by ID and retrieve a known failure record. Validate arguments, allow-list registered tools, enforce timeouts and handle failures. Keep tool execution in application code; do not give the model unrestricted shell access or credentials.

**Evidence:** Demo of successful tool use and safe rejection of invalid arguments.

**January gate:** Explain the LLM request lifecycle, structured output, tool calling, context limits, latency and cost. Run without hardcoded secrets. Distinguish deterministic application code from probabilistic model output.

## February — RAG foundations and retrieval quality

**Monthly outcome:** An engineering-documentation assistant that returns evidence-backed answers and source references.

### Weekend 1 — Ingestion and chunking
**Learn:** document parsing; normalisation; chunk size and overlap; semantic boundaries; metadata; deduplication; document updates.

**Build:** Ingest a small, non-sensitive set of project documentation and synthetic test reports. Preserve source, section, version and stable chunk identifiers. Implement deterministic chunking.

**Evidence:** Ingestion script, corpus manifest and chunk inspection output.

### Weekend 2 — Embeddings and retrieval
**Learn:** embeddings; vector similarity; vector index basics; semantic versus keyword search; metadata filtering; top-k retrieval.

**Build:** Generate embeddings using one provider/model. Store vectors in one vector database. Implement top-k retrieval and metadata filters. Return source identifiers and similarity scores as diagnostic metadata.

**Evidence:** Query set with expected relevant documents and observed retrieval results.

### Weekend 3 — RAG answer generation and baseline evaluation
**Learn:** context construction; context-window budgeting; grounded-answer instructions; citation formatting; unsupported-answer behaviour; Recall@k and MRR.

**Build:** Connect retrieval to the LLM. Return answers with document/section citations. State when evidence is insufficient. Create 15–20 questions with expected source documents.

**Evidence:** Demo with supported and unsupported questions; record retrieval misses and incorrect citations.

**February gate:** Explain ingestion, chunking, embeddings, indexing, retrieval, context assembly and generation. Diagnose whether a poor answer came from source quality, chunking, retrieval, ranking, context or generation.

## March — Agents, orchestration and MCP

**Monthly outcome:** A bounded agent workflow using approved tools, with explicit approval for sensitive actions.

### Weekend 1 — Agent loop and workflow design
**Learn:** LLM call versus tool-calling workflow versus agent; state transitions; routing; planning; bounded execution; deterministic versus model-driven decisions.

**Build:** Implement classify request → retrieve evidence → choose allowed tool → synthesise response. Set maximum tool iterations, timeout and execution budget. Record state transitions.

**Evidence:** Sequence diagram and tests for iteration limits and timeout behaviour.

### Weekend 2 — MCP and integration boundaries
**Learn:** MCP host, client and server; tools, resources and prompts; schemas; capability discovery; authentication and trust boundaries.

**Build:** Implement a small MCP server exposing safe read-only engineering tools using the current official SDK. Connect the assistant through a client. Validate input/output schemas and document identity and permissions.

**Evidence:** Local end-to-end MCP demo and architecture diagram. Explain how MCP differs from a custom function-calling interface.

### Weekend 3 — Safety, approvals and audit
**Learn:** prompt injection; untrusted retrieved content; least privilege; confused-deputy risk; human approval; audit records; data minimisation.

**Build:** Treat retrieved documents and tool output as untrusted data, not instructions. Add approval for a simulated state-changing action. Record actor, requested action, approval, timestamp and outcome. Test unauthorised calls and malicious retrieved instructions.

**Evidence:** Threat model with at least five threats and mitigations; demo of blocked and approved simulated actions.

**March gate:** Explain agent loops, orchestration, MCP boundaries and permissions. Demonstrate bounded execution and auditable calls. Explain when deterministic workflows are preferable.

## April — AI evaluation and production quality

**Monthly outcome:** A repeatable evaluation harness that makes quality regressions visible.

### Weekend 1 — Evaluation dataset and baseline
**Learn:** evaluation dataset design; reference answers versus reference evidence; golden datasets; edge cases; versioning; human review.

**Build:** Expand to at least 30–40 cases across answerable, unanswerable, ambiguous and adversarial questions. Define expected sources and tool behaviour. Version the dataset and record a baseline.

**Evidence:** Dataset, coverage categories and baseline report.

### Weekend 2 — Retrieval and answer evaluation
**Learn:** retrieval recall and ranking; answer relevance; faithfulness; correctness; LLM-as-judge limitations; evaluator calibration.

**Build:** Evaluate retrieval separately from generation. Add deterministic citation and schema checks. Add one LLM-based evaluator and manually inspect disagreements. Compare one retrieval or prompt change against baseline.

**Evidence:** Before/after table and examples of false positives and false negatives. Use Promptfoo, DeepEval or Ragas only where it adds measurable value.

### Weekend 3 — Tracing, cost and regression gate
**Learn:** traces and spans; prompt/model versioning; latency and token budgets; fallback; rate limits.

**Build:** Record request ID, prompt version, model, retrieved chunk IDs, tool calls, latency and token usage. Add a CI evaluation command and fail on clearly defined critical regressions. Redact secrets and sensitive content.

**Evidence:** Successful and failed traces, CI evaluation output and cost/latency report.

**April gate:** Explain retrieval evaluation versus answer evaluation. Demonstrate repeatable regression detection. Explain why an LLM judge is not ground truth.

## May — Backend engineering and data design

**Monthly outcome:** A maintainable backend application around the AI prototype.

### Weekend 1 — Python service architecture
**Learn:** application layering; separation of concerns; dependency injection; configuration; async I/O; error taxonomy; API response design.

**Build:** Expose the assistant through FastAPI or an equivalent Python API framework. Separate API, service, provider, retrieval and persistence modules. Add validation, consistent errors and unit tests.

**Evidence:** Architecture diagram and tested API endpoints.

### Weekend 2 — PostgreSQL and persistence
**Learn:** relational modelling; keys and constraints; transactions; isolation basics; indexes; query plans; migrations.

**Build:** Persist workflow runs, tool audit events and evaluation metadata. Add migrations and indexes for main lookup paths. Test rollback and duplicate requests.

**Evidence:** ER diagram, migrations and example query plan.

### Weekend 3 — Authentication and API security
**Learn:** authentication versus authorisation; OAuth 2.0/OIDC concepts; token validation; role/permission checks; tenant isolation; rate limiting; secret management.

**Build:** Add a suitable authentication mechanism for the demo. Protect routes and enforce permissions server-side. Add a bounded-request policy. Test unauthenticated, unauthorised and cross-tenant access.

**Evidence:** API security test results and updated threat model.

**May gate:** Explain the service architecture and data model. Demonstrate authenticated endpoints and permission checks. Debug an API/database failure without depending on the LLM.

## June — Containers, CI/CD and cloud deployment

**Monthly outcome:** Reproducible deployment with a verifiable release path and rollback procedure.

### Weekend 1 — Docker
**Learn:** images, layers, containers, networks and volumes; multi-stage builds; minimal runtime images; non-root execution; environment configuration.

**Build:** Create Dockerfile and local Compose setup for service and database. Add health checks. Run as non-root where practical. Scan the image and address material findings.

**Evidence:** Reproducible local startup and image scan output.

### Weekend 2 — CI/CD quality gates
**Learn:** pipeline stages; dependencies and parallelism; artefacts and provenance; unit, integration, security and AI-evaluation gates; environment promotion.

**Build:** Add CI for lint, type checks, unit tests, integration tests and AI evaluation. Publish a versioned image. Cache dependencies safely and use protected CI secrets.

**Evidence:** Successful pipeline run and documented gate rationale.

### Weekend 3 — Cloud deployment and rollback
**Learn:** compute, networking, identity and managed database basics in one cloud; environment separation; health probes; deployment strategy; rollback.

**Build:** Deploy to a low-cost controlled development/staging environment. Configure health checks and restricted access. Simulate a bad release and roll back. Record actual cost and clean up unused resources.

**Evidence:** Deployment diagram, deployment log and rollback evidence. Never publish credentials, public admin endpoints or sensitive logs.

**June gate:** Deploy from commit through CI/CD. Explain identity, network and secret boundaries. Demonstrate health checks and rollback. Estimate demo operating cost.

## July — Distributed systems and Kafka

**Monthly outcome:** Event-driven workflow with durable processing and observable failure behaviour.

### Weekend 1 — Distributed systems foundations
**Learn:** service boundaries; synchronous versus asynchronous communication; partial failure; network partitions; timeouts; at-most-once, at-least-once and effectively-once processing; consistency.

**Build:** Draw context and container diagrams. Identify data ownership and service contracts. Define failure cases for API, database, broker and model provider.

**Evidence:** Architecture diagrams and failure-mode table.

### Weekend 2 — Kafka fundamentals
**Learn:** topics, partitions, brokers, producers and consumers; consumer groups and offsets; ordering; delivery semantics; replay.

**Build:** Publish test-run events to Kafka. Consume them in a separate worker. Persist processing status. Demonstrate consumer restart and replay.

**Evidence:** Producer/consumer demo and explanation of ordering and offsets.

### Weekend 3 — Idempotency and failure recovery
**Learn:** idempotency keys; deduplication; retries and backoff; poison messages; dead-letter queues; outbox pattern.

**Build:** Add idempotent event handling. Simulate duplicate events and consumer failure. Route poison events to a dead-letter topic. Document recovery and operator actions.

**Evidence:** Failure/recovery tests and updated sequence diagram.

**July gate:** Explain delivery semantics without claiming magical exactly-once behaviour. Demonstrate duplicate-safe processing and replay.

## August — Reliability, performance and operations

**Monthly outcome:** Service with reliability objectives, actionable telemetry and repeatable failure tests.

### Weekend 1 — Observability
**Learn:** structured logs; metrics; distributed traces; correlation IDs; RED/USE signals; service-level indicators; alert quality.

**Build:** Instrument API, database and worker paths. Propagate request/trace correlation. Create a dashboard for request rate, errors, latency and queue processing. Exclude sensitive data from telemetry.

**Evidence:** End-to-end trace and dashboard screenshot/export.

### Weekend 2 — SLOs and resilience
**Learn:** SLIs, SLOs and error budgets; timeouts; retries; circuit breakers; bulkheads; backpressure; graceful degradation.

**Build:** Define two or three measurable SLIs and provisional SLO targets. Add bounded retries and timeout policies. Simulate provider/database outages and verify fallback and recovery.

**Evidence:** SLO rationale and failure-test results. Targets must be based on measured behaviour, not invented production claims.

### Weekend 3 — Performance and incident exercise
**Learn:** representative load tests; throughput; p95/p99 latency; saturation; query analysis; connection pools; incident postmortems.

**Build:** Run a small k6 or equivalent load test. Identify one bottleneck and implement a justified improvement. Simulate an incident and write a blameless postmortem.

**Evidence:** Reproducible test command, before/after metrics and postmortem.

**August gate:** Explain reliability objectives and current limits. Diagnose a failure from telemetry. Show one measured performance improvement and explain what remains unproven at this scale.

## September — Quality platform architecture

**Monthly outcome:** Platform foundation that ingests test execution data and supports traceable quality analysis.

### Weekend 1 — Domain and architecture
**Learn:** quality platform domain modelling; pipeline/test data contracts; ingestion/storage/query boundaries; multi-team ownership and access.

**Build:** Define first supported CI/test report format. Create domain model and architecture diagrams. Write ADRs for ingestion and storage. Define non-goals.

**Evidence:** Architecture proposal, schema and ADRs.

### Weekend 2 — Ingestion and traceability
**Learn:** robust parsing; schema validation; idempotent ingestion; build, commit, environment and test identifiers; provenance.

**Build:** Ingest a test report. Persist run, suite, test and failure data. Link results to commit/build/environment. Test malformed reports and duplicate ingestion.

**Evidence:** End-to-end ingestion demo and data-integrity tests.

### Weekend 3 — Quality signals and query/dashboard
**Learn:** flaky-test indicators and limitations; failure trends; change correlation; release readiness versus simplistic pass-rate thresholds.

**Build:** Expose APIs or a minimal dashboard for run history and failure trends. Separate product, test and infrastructure failures only where evidence allows. Preserve an unknown category.

**Evidence:** Working run-history view/API and quality-signal definitions.

**September gate:** Another engineer can ingest and query a report using documented instructions. Results are traceable to source run and commit. Uncertainty is visible.

## October — AI quality intelligence and impact

**Monthly outcome:** AI-assisted failure analysis that is evaluated and does not silently become a release authority.

### Weekend 1 — Failure classification
**Learn:** failure taxonomy; labelled examples; deterministic rules versus model classification; evidence extraction; confidence limitations; human review.

**Build:** Create a labelled dataset of representative synthetic or suitably sanitised failures. Implement deterministic baseline rules and LLM-assisted classification with evidence references. Include unknown/needs-review.

**Evidence:** Dataset and baseline/model comparison.

### Weekend 2 — Evaluation and release-risk evidence
**Learn:** precision, recall and confusion matrices; false-positive/negative cost; calibration; risk aggregation; explainability.

**Build:** Evaluate on held-out examples. Show evidence behind classifications. Build a release-risk summary with caveats. Do not let an unvalidated model automatically approve or block releases.

**Evidence:** Evaluation report, confusion matrix and documented risk logic.

### Weekend 3 — CI integration and impact measurement
**Learn:** CI workflow integration; developer adoption; baseline/after measurement; operational ownership and maintenance cost.

**Build:** Integrate with a sample CI workflow. Measure investigation time on a defined set of example failures. Compare manual baseline with assisted workflow and record misclassifications and human-review steps.

**Evidence:** Demo, reproducible measurement and engineering impact report.

**October gate:** Demonstrate the platform end-to-end. Quantify results with an explicit sample and method. Explain why AI output remains advisory.

## November — Staff-level influence and FDE discovery

**Monthly outcome:** Evidence of technical decision leadership and ability to turn ambiguous problems into scoped solutions.

### Weekend 1 — Staff Quality case study
Prepare a problem statement and baseline, stakeholders and scope, architecture and quality strategy, adoption plan, operating model, metrics, trade-offs and lessons.

**Deliverable:** Written case study of a quality improvement beyond one test suite. Use real work only where disclosure is permitted; otherwise anonymise or use the portfolio project.

### Weekend 2 — FDE discovery and solution scoping
**Learn:** problem discovery; stakeholder interviews; workflow mapping; constraints; data access; security; success criteria; proof-of-value scoping and handover.

**Build:** Write a realistic customer discovery brief for an engineering operations problem. Define users, workflow, pain points, constraints and measurable outcomes. Scope a two-week proof of value with non-goals and risks.

**Deliverable:** Discovery brief, solution proposal and acceptance criteria.

### Weekend 3 — Architecture review and leadership
Practise presenting an architecture decision and alternatives; review a design for reliability, security, operability and testability; write an ADR and blameless postmortem; prepare a mentoring or standards-adoption example.

**Deliverable:** Two architecture case studies and technical leadership evidence log.

**November gate:** Explain influence, adoption and outcomes, not just personal implementation. Show how disagreement and trade-offs were handled.

## December — Interview and portfolio readiness

**Monthly outcome:** Coherent portfolio and evidence-based preparation for both target roles.

### Weekend 1 — FDE interviews
Practise customer discovery; design an integration-heavy AI solution; explain RAG, agents, tool calling, MCP and evaluation; discuss authentication, privacy, deployment, observability, latency and cost; explain rollout and handover.

**Deliverable:** 15-minute project walkthrough and 45-minute system design practice.

### Weekend 2 — Staff Quality interviews
Practise designing a quality platform for multiple teams; defining quality strategy for a distributed product; discussing testability, release risk, observability and reliability; reducing flaky tests and diagnostic time; defending architecture and prioritisation.

**Deliverable:** Staff Quality architecture walkthrough and written design exercise.

### Weekend 3 — Portfolio and gap review
Review README quality and reproducibility. Remove secrets, unused dependencies and misleading claims. Verify CI and demo instructions. Add diagrams, ADRs and measured outcomes. Update resume with ownership, scope and evidence. Identify remaining gaps honestly.

**Deliverable:** Portfolio index, resume evidence pack and 2028 development backlog.

**December gate:** Demonstrate projects without relying only on a prepared video. Explain decisions and failure modes. State accurately what has and has not been deployed or used in production. Apply only where evidence matches role requirements.

---

## 4. Interview question bank

Use these as recurring oral exercises. Answer aloud, draw diagrams and write short design notes. Definitions alone are insufficient.

### LLM engineering
1. What happens between sending a prompt and receiving a model response?
2. How do token budgets and context windows affect application design?
3. When would you use structured output instead of parsing free-form text?
4. How do you handle rate limits, timeouts and malformed responses?
5. How would you measure model latency and token cost?
6. What belongs in application code rather than the prompt?

### RAG
1. Explain the complete ingestion and query pipeline.
2. How would you select chunk size and overlap?
3. When is hybrid search better than vector-only retrieval?
4. How do metadata filters and reranking affect retrieval?
5. How would you diagnose an answer with incorrect citations?
6. How do you evaluate retrieval independently from generation?
7. How would you handle document updates and access control?

### Agents and MCP
1. What distinguishes an agent from a deterministic workflow?
2. Explain the agent execution loop and stopping conditions.
3. How do you prevent an agent from invoking unauthorised tools?
4. Explain MCP host, client and server responsibilities.
5. How do you handle tool failure, duplicate execution and partial completion?
6. How do you defend against prompt injection in retrieved content?
7. Which actions require human approval and why?

### Evaluation and AI quality
1. What is the difference between correctness, relevance and faithfulness?
2. What are the limitations of LLM-as-judge?
3. How would you build a representative evaluation dataset?
4. How do you detect regressions after a prompt or model change?
5. How do you evaluate tool-selection accuracy?
6. How would you balance quality, latency and cost?

### Backend and distributed systems
1. How would you design an authenticated API for the assistant?
2. Explain transaction boundaries and idempotency.
3. What happens when a Kafka consumer processes the same event twice?
4. How do retries create duplicate side effects?
5. How would you design dead-letter and replay processes?
6. Explain eventual consistency and its user-visible consequences.
7. How do you trace a request across multiple services?

### Staff Quality and FDE
1. How would you establish quality strategy across several teams?
2. Which release indicators are actionable and which are vanity metrics?
3. How would you improve testability at architecture-design time?
4. How do you persuade teams to adopt a shared quality platform?
5. How do you discover the real problem behind a customer's request?
6. How do you scope a proof of value and define acceptance criteria?
7. How do you communicate risk when evidence is incomplete?

---

## 5. Monthly review template

Copy this into the learning log at the end of each month:

    ## 2027-MM — Monthly Review

    ### Planned outcome
    -

    ### What I built
    -

    ### Evidence
    - Commit / PR:
    - Tests / experiments:
    - Demo / screenshots:
    - Metrics:

    ### What I can now explain without notes
    -

    ### What failed or remains unclear
    -

    ### Architecture decision / trade-off
    -

    ### Next month's carry-over
    -

    ### Self-assessment (1–5, with evidence)
    - Build capability:
    - Debugging capability:
    - Architecture reasoning:
    - Operational understanding:
    - Communication:

Scores expose gaps; they do not manufacture progress. A score of 5 requires evidence and the ability to explain the work independently.

## 6. Career evidence ledger

| Capability | Evidence to collect | Outcome measure |
|---|---|---|
| Production coding | Service, tests, review and deployment | Working, reproducible service |
| RAG engineering | Corpus, retrieval tests and citations | Retrieval/answer evaluation |
| Agent engineering | Tool schemas, permissions and audit | Tool success and safety tests |
| AI evaluation | Dataset and regression pipeline | Quality metrics and regression findings |
| Cloud operations | Deployment, monitoring and rollback | Recovery evidence and cost |
| Distributed systems | Kafka workflow and failure tests | Duplicate handling and recovery |
| Staff Quality | Cross-team platform/standard adoption | Adoption, investigation time or release-risk improvement |
| FDE | Discovery brief and deployed solution | User outcome and acceptance criteria |
| Leadership | ADRs, reviews, mentoring and influence | Decisions adopted and outcomes |

Do not invent percentages or business impact. Establish a baseline, define the measurement method, collect results and report sample size and limitations.

## 7. Scope-control rules

- One primary cloud provider, one vector store and one primary LLM provider initially.
- Do not build multi-agent systems unless simpler workflows cannot meet the requirement.
- Do not introduce Kubernetes before understanding the Dockerised service and deployment pipeline.
- Do not claim production readiness based on a local demo.
- Do not use LLM-generated confidence as a substitute for measured accuracy.
- Do not let AI output autonomously approve a release without validated controls and explicit organisational authority.
- Prefer a small, tested, documented feature over a large unfinished architecture.
- Reuse the existing quality-engineering framework where technically appropriate.
- Preserve the fourth weekend as rest.

## 8. Operating principles

> Learn the concept, build the smallest working version, test its failure modes, measure it, document the trade-off.

> An agent that can call a tool is a demo. An agent with permissions, evaluations, traces and recovery behaviour is an engineering system.

> Staff-level impact is measured by the engineering capability other teams can use, not by the number of frameworks one person maintains.

> Customer value is not the demo. It is the measurable improvement after deployment.

> Never claim reliability you have not measured.
