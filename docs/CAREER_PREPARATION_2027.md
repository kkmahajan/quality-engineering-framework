# 2027 Engineering Career Preparation Plan

**Target roles:** Forward Deployed Engineer (FDE) and Staff Quality Engineer / Quality Architect  
**Timeline:** January–December 2027  
**Study constraint:** Weekends only; three focused study weekends per month and one rest weekend.

## Detailed execution plan

The companion [detailed 36-weekend execution plan](./CAREER_PREPARATION_2027_DETAILED.md) breaks the roadmap into three study weekends per month, with specific learning objectives, implementation tasks, evidence requirements, interview questions and monthly exit gates.

## 1. Career strategy

Prepare for both roles through one shared engineering foundation.

- **FDE direction:** discover real operational/customer problems, design and build integrations and AI-enabled solutions, deploy them, and demonstrate measurable outcomes.
- **Staff Quality direction:** define quality strategy, engineer reliable systems, build reusable quality platforms, influence architecture, and improve engineering outcomes across teams.

The professional positioning to develop is:

> An engineer who can design, build, deploy and operate AI-enabled systems while establishing engineering quality and reliability across teams.

Use Staff Quality Engineering as the primary career foundation and FDE as an adjacent expansion. The two tracks share substantial technical ground, but FDE additionally requires customer discovery and solution delivery; Staff Quality additionally requires organisation-wide technical influence.

## 2. Honest starting-point assessment

This assessment is based on the experience and projects documented so far, not a formal technical interview or complete source-code audit.

| Capability | Starting assessment | Development need |
|---|---|---|
| API and integration testing | Strong | Move from validating APIs to designing and building them |
| Web and mobile automation | Strong | Use as a foundation, not the main differentiator |
| Framework engineering | Developing–strong | Demonstrate architecture, extensibility and maintainability |
| AI-assisted development | Developing–strong | Demonstrate actual AI application engineering |
| Python application development | Developing | Build production-style services |
| Java / Spring Boot | Developing | Deepen backend engineering |
| CI/CD and quality gates | Developing | Own pipeline architecture, deployment and release controls |
| Distributed systems | Developing–weak | Deepen consistency, concurrency and failure-handling knowledge |
| Cloud and Kubernetes | Gap | Deploy and operate applications |
| System architecture | Gap | Make and defend architecture decisions |
| LLM, RAG and agent engineering | Developing / unproven | Build, evaluate, secure and operate real systems |
| Observability and production operations | Developing–weak | Work with metrics, traces, SLOs and recovery |
| Customer discovery and solution delivery | Unproven | Important for FDE |
| Cross-team technical leadership | Developing | Demonstrate influence beyond the immediate team |

The central transition is from validating systems built by others to engineering systems, owning their operational behaviour and influencing how other engineers build them.

The three highest-priority gaps are:
1. Production engineering: independently build, deploy and maintain backend applications.
2. Architecture and reliability: reason about failure, load, retries, concurrency, consistency and partial outages.
3. Technical leadership: influence architecture, standards and quality outcomes beyond assigned individual work.

## 3. Weekend study model

Preserve the existing schedule:

| Day | Time | Activity |
|---|---:|---|
| Saturday | 07:00–10:30 | Deep technical learning and implementation |
| Sunday | 08:00–09:30 | Practical exercises |
| Sunday | 18:00–19:00 | Review, documentation and learning log |

- Three study weekends per month.
- One full rest weekend per month.
- Six focused hours per study weekend.
- Planned technical study: approximately 18 hours per month / 216 hours per year.

Use relevant work opportunities to apply the learning. Project delivery and real engineering ownership matter more than course completion.

## 4. Revised 12-month roadmap

LLM, RAG and Agentic AI are deliberately moved to the beginning because they are important interview topics for AI-focused FDE roles and a useful differentiator for Staff Quality Engineering. Backend, security and operational fundamentals must be learned alongside them rather than postponed indefinitely.

### Phase 1 — LLM engineering (January)

**Learn**
- LLM APIs, model selection and SDK usage.
- Tokens, context windows and sampling parameters.
- Prompt design and system instructions.
- Structured outputs and schema validation.
- Function/tool calling.
- Streaming, async execution and error handling.
- Latency and token-cost optimisation.

**Deliverable:** A Python LLM application with structured outputs, tool calling, logging and basic evaluation.

**Exit criteria**
- Explain the request/response lifecycle and model trade-offs.
- Implement tool calling and handle malformed or failed responses.
- Explain token usage, latency and cost.

### Phase 2 — RAG engineering (February)

**Learn**
- Document ingestion and preprocessing.
- Chunking strategies and metadata.
- Embeddings and vector databases.
- Semantic and hybrid retrieval.
- Metadata filtering and reranking.
- Context construction and source citations.
- Retrieval evaluation and hallucination analysis.

**Deliverable:** A RAG application that answers questions from engineering documentation and cites its sources.

**Exit criteria**
- Explain the complete ingestion and retrieval pipeline.
- Compare retrieval strategies and their trade-offs.
- Evaluate retrieval quality and answer faithfulness.

### Phase 3 — Agentic AI and MCP (March)

**Learn**
- Agent execution loops and tool selection.
- Tool calling versus deterministic workflows.
- Agent orchestration and workflow design.
- MCP client/server architecture, tools and resources.
- State, session and memory management.
- Human-in-the-loop approval.
- Permissions, prompt injection and tool security.

**Deliverable:** An AI engineering assistant that retrieves documentation, invokes approved APIs and records its actions.

**Exit criteria**
- Explain when an agent is justified and when deterministic code is safer.
- Implement controlled tool execution and approval boundaries.
- Explain agent failure modes and recovery.

### Phase 4 — AI evaluation and production readiness (April)

**Learn**
- Evaluation datasets and ground truth.
- Retrieval quality, answer relevance and faithfulness.
- Tool-selection and tool-execution accuracy.
- Regression evaluation.
- Tracing and observability.
- Latency, reliability and token-cost monitoring.
- Promptfoo, DeepEval and Ragas.

**Deliverable:** A repeatable evaluation framework for RAG and agent workflows.

**Exit criteria**
- Measure AI quality rather than relying on subjective demonstrations.
- Build regression datasets and compare changes.
- Trace failures across retrieval, model and tool execution.
- Explain security, latency and cost trade-offs.

### Phase 5 — Backend and cloud engineering (May–June)

**Learn**
- Python application architecture and advanced programming.
- Java / Spring Boot backend engineering.
- REST API design, authentication and authorisation.
- PostgreSQL, data modelling, transactions and indexes.
- Docker and container fundamentals.
- Kubernetes fundamentals.
- One primary cloud platform: Azure or AWS.
- CI/CD, deployment strategies, health checks and rollback.

**Deliverable:** Deploy the AI application as a containerised service with authentication, automated tests, monitoring and rollback capability.

**Exit criteria**
- Build and debug backend services independently.
- Explain the path from commit to production deployment.
- Troubleshoot deployment and application failures.
- Demonstrate a safe rollback.

### Phase 6 — Distributed systems and reliability (July–August)

**Learn**
- Microservices and service boundaries.
- Kafka and event-driven architecture.
- Idempotency, retries, timeouts and dead-letter queues.
- Eventual consistency and transaction boundaries.
- Caching, concurrency and database performance.
- Resilience, scalability and failure analysis.
- SLIs, SLOs and error budgets.
- Logs, metrics and distributed tracing.

**Deliverable:** An AI-enabled distributed application with reliable event processing, failure recovery and observable behaviour.

**Exit criteria**
- Explain what happens when individual components fail.
- Defend service boundaries and consistency choices.
- Demonstrate retries, idempotency and recovery.
- Identify bottlenecks and propose reliability improvements.

### Phase 7 — Staff Quality Engineering platform (September–October)

**Learn**
- Quality platform architecture.
- Test orchestration and CI/CD integration.
- AI-assisted failure classification.
- Risk-based test selection and regression.
- Requirements-to-test traceability.
- Release-risk analysis and explainable quality indicators.
- Cross-team quality standards and developer experience.

**Deliverable:** Extend the existing quality-engineering framework into an AI-enabled quality platform that ingests execution data, correlates failures, classifies likely causes and provides explainable release-risk evidence.

**Exit criteria**
- Another engineer can use the platform without your intervention.
- Demonstrate measurable reduction in investigation time, test effort or release risk.
- Explain architecture, limitations and trade-offs.
- Show impact beyond a single test suite or individual contributor task.

### Phase 8 — Leadership and interview readiness (November–December)

**Learn and practise**
- FDE technical discovery and solution scoping.
- AI system design, RAG and agent architecture.
- Security and production AI trade-offs.
- Staff Quality architecture and platform strategy.
- Distributed systems and reliability interviews.
- Architecture reviews, ADR defence and incident postmortems.
- Technical roadmaps, prioritisation and mentoring.
- Stakeholder communication and solution handover.

**Deliverable:** Three demonstrable projects, architecture documentation, measurable outcomes, two architecture case studies and interview-ready examples of technical leadership.

**Exit criteria**
- Lead a system design discussion and defend trade-offs.
- Demonstrate a deployed, production-style solution.
- Explain how engineering decisions improved reliability, cost, speed or customer outcomes.

## 5. Portfolio projects

Build three connected projects rather than many disconnected demos.

### Project 1 — Enterprise AI Operations Agent

**Primary signal:** FDE

- Python backend and LLM integration.
- RAG over engineering documentation.
- Enterprise API integrations and MCP tools.
- Authentication, permissions and audit trail.
- Human approval for sensitive actions.
- LLM evaluation, tracing and cost tracking.

**Evidence:** A real workflow automated safely, with measured time saved, fewer manual steps or improved diagnostic turnaround.

### Project 2 — Distributed Systems Platform

**Primary signal:** Staff engineering

- Java / Spring Boot services.
- Kafka and PostgreSQL.
- Docker and Kubernetes.
- Retry, idempotency and failure recovery.
- Metrics, logs and distributed tracing.

**Evidence:** Demonstrate failure handling, recovery, performance and architecture trade-offs.

### Project 3 — AI Engineering Quality Platform

**Primary signal:** Staff Quality

Extend the existing quality-engineering framework rather than starting over.

- Test execution orchestration.
- CI/CD integration.
- Failure intelligence and classification.
- Risk-based regression.
- AI evaluation and traceability.
- Explainable release-quality reporting.

**Evidence:** Demonstrate improved release confidence, reduced investigation time or lower testing costs.

For every project, maintain:
- GitHub source and meaningful commit history.
- Architecture diagram and ADRs.
- Setup and deployment documentation.
- Automated tests and CI pipeline.
- Demonstration and reproducible results.
- Metrics, limitations and future improvements.
- Clear explanation of your personal engineering contribution.

## 6. Skill priorities

| Skill | Priority | Required depth |
|---|---|---|
| LLM APIs and application engineering | Critical | Build and debug real applications |
| RAG and retrieval evaluation | Critical | Design and evaluate retrieval pipelines |
| Agentic AI and MCP | Critical | Secure tool use and orchestration |
| Python | Critical | Production-style services |
| System design | Critical | Design and defend architectures |
| Cloud and Docker | Critical | Deploy and troubleshoot services |
| Distributed systems | Critical | Understand failure and recovery |
| PostgreSQL and SQL | High | Data modelling and performance |
| Kafka | High | Event-driven design |
| Kubernetes | High | Deploy and operate workloads |
| Observability | High | Logs, metrics, traces and SLOs |
| CI/CD | High | Reliable pipelines and release gates |
| Java / Spring Boot | High | Backend and service engineering |
| TypeScript | Medium | Application and integration work |
| Additional UI automation tools | Low | Reuse existing expertise |

Deprioritise collecting more browser automation frameworks, AI coding assistants and certificates. Prioritise engineering depth, working systems and measurable outcomes.

## 7. Staff Quality Engineer expectations

Staff Quality Engineering is not simply senior automation engineering. The difference is scope and influence.

| Senior QE / SDET | Staff Quality Engineer |
|---|---|
| Maintains test frameworks | Defines quality platform strategy |
| Tests features | Influences system design for testability and reliability |
| Investigates failures | Establishes prevention and diagnostic systems |
| Owns team test execution | Improves quality across teams |
| Reports test results | Defines meaningful quality and reliability indicators |
| Automates test cases | Builds reusable engineering capabilities |
| Supports releases | Influences release risk and operational readiness |

Evidence to build:
- Lead at least one cross-team engineering improvement.
- Define and document quality standards.
- Influence testability and reliability requirements during design.
- Introduce measurable release-quality indicators.
- Mentor engineers in testing and engineering practices.
- Own a reusable engineering capability beyond one project.

A Staff title is not required to demonstrate Staff-level behaviour.

## 8. Monthly scorecard

| Month | Main focus | Required evidence |
|---|---|---|
| January | LLM engineering | Working LLM app with structured output and tools |
| February | RAG | Retrieval app with source citations |
| March | Agents and MCP | Controlled tool-using assistant |
| April | AI evaluations | Repeatable evaluation suite and traces |
| May | Backend engineering | Authenticated API and PostgreSQL |
| June | Cloud and deployment | Containerised deployment and rollback |
| July | Distributed systems | Kafka-based event-driven service |
| August | Reliability | Failure recovery, observability and ADRs |
| September | Quality platform | Platform ingestion and execution pipeline |
| October | AI quality intelligence | Failure classification and release-risk evidence |
| November | Leadership and system design | Architecture case studies and cross-team impact |
| December | Interview readiness | Project demos, resume and mock interviews |

## 9. December 2027 success criteria

| Area | Minimum credible outcome |
|---|---|
| Software engineering | Independently build and debug backend services |
| AI engineering | Build an evaluated agent with controlled integrations |
| RAG | Explain and measure ingestion, retrieval and answer quality |
| Cloud | Deploy and troubleshoot a containerised application |
| Architecture | Design and explain a distributed system |
| Quality engineering | Own a reusable quality platform or cross-team initiative |
| Reliability | Demonstrate monitoring, recovery and failure analysis |
| Leadership | Show technical influence beyond individual test execution |
| FDE readiness | Demonstrate a complete problem-to-deployment solution |
| Interview readiness | Defend design decisions and engineering trade-offs |

After 12 months, the intended application targets are Staff Quality Engineer / Quality Architect roles where platform engineering and technical leadership are central, and Senior FDE / AI-focused solution engineering roles where production coding and customer-facing evidence match the job requirements.

This plan does not guarantee Staff-level readiness. Staff scope, organisational influence and production outcomes must be demonstrated. Staff Software Engineer is a separate and larger transition.

## 10. January 2027 first assignment

Build a Python-based AI engineering assistant that can inspect test execution information, summarise failures and return structured findings.

Start with:
1. LLM API integration and structured outputs.
2. Two useful tools with explicit input schemas.
3. Error handling and structured logging.
4. A small evaluation dataset.
5. A short README explaining architecture and limitations.

Use AI tools to accelerate implementation, but understand and be able to explain every important design decision.

> Build AI systems that can be evaluated, secured, deployed and trusted — not just agents that can produce convincing answers.

> Don't measure engineering growth by how much code you generate. Measure it by how much of the system you can understand, own and improve.
