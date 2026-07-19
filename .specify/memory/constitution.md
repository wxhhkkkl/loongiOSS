<!--
  Sync Impact Report
  ==================
  Version change: 1.0.0 → 2.0.0 (MAJOR)
  Modified sections:
    - Technical Standards: Java 8/Spring Boot → Python 3.11+/FastAPI/Vue 3
  Reason: User directive to switch backend from Java to Python
  Templates requiring updates:
    - specs/001-smart-device-admin/plan.md  ✅ updated — Constitution Check reflects Python stack with waivers resolved
  Follow-up TODOs: None
-->

# KJBOSS2000 Platform Constitution

## Core Principles

### I. Test-Driven Development (TDD) — NON-NEGOTIABLE

All feature development MUST follow the TDD cycle:

- **Write tests first**: Unit tests and integration tests MUST be written before any
  implementation code.
- **Verify failure**: Tests MUST be confirmed to fail before implementation begins.
- **Red-Green-Refactor**: Implement the minimum code to pass tests → confirm all tests
  pass (green) → refactor for quality while keeping tests green.
- **Test coverage**: Every public method, API endpoint, and business rule MUST have
  corresponding tests. Test-only helper utilities are exempt.
- **No deferred testing**: Writing tests "later" is prohibited. Tests are part of the
  definition of done for every task.

**Rationale**: TDD ensures code correctness from the start, prevents regressions, and
produces a maintainable test suite that serves as living documentation of expected
behavior.

### II. Code Readability

Code MUST be written for human readers first, machine execution second:

- **Naming**: Classes, methods, and variables MUST use clear, descriptive names that
  convey intent without requiring additional context. Avoid abbreviations unless they
  are universally recognized in the domain (e.g., `req`/`resp` for HTTP, `dao` for
  data access).
- **Method size**: Methods SHOULD be short and focused on a single responsibility.
  Methods exceeding 30 lines MUST be justified with a comment explaining why
  decomposition is not feasible.
- **Formatting**: The project MUST apply consistent formatting across all source files.
  Use the project's configured formatter (IDE code style configuration); no
  ad-hoc formatting deviations.
- **Complexity**: Prefer simple, straightforward solutions. Nested conditionals beyond
  3 levels MUST be refactored. YAGNI (You Aren't Gonna Need It) — do not build for
  hypothetical future requirements.
- **Self-documenting code**: Code structure and naming SHOULD minimize the need for
  explanatory comments. When the code itself cannot fully convey the rationale (e.g.,
  business rule origins, workaround reasons), comments are required (see Principle III).

**Rationale**: Readable code reduces onboarding time, lowers bug rates, and makes
maintenance sustainable across team changes. The platform's long lifecycle
(since 2019) demands code that remains comprehensible years later.

### III. Key Comments

Critical sections of the codebase MUST include clear, maintainable comments:

- **Public APIs**: Every public class, interface, and method MUST have a doc comment
  describing its purpose, parameters, return values, and any preconditions or
  side effects.
- **Business logic**: Non-obvious business rules, calculation formulas, and decision
  branches MUST be annotated with the business rationale (the "why", not the "what").
- **Complex algorithms**: Any algorithm that is not immediately obvious from reading
  the code MUST have an explanatory comment describing the approach and any
  performance or correctness considerations.
- **Workarounds & hacks**: Any code that exists to work around a bug, limitation, or
  quirk in a dependency or external system MUST be marked with a `// WORKAROUND:`
  comment explaining the issue and the condition under which the workaround can
  be removed.
- **Comment maintenance**: Comments are part of the code. When code changes, its
  associated comments MUST be updated to match. Stale comments are bugs.
- **Language**: Comments MUST be written in the same language as the surrounding code
  base convention. For this project, use Chinese for business logic explanations
  where clarity benefits, and English for technical API documentation (Javadoc).

**Rationale**: A rapid-development platform generates significant amounts of code
(code generators, templates). Human-written comments distinguish generated boilerplate
from intentional design decisions and preserve institutional knowledge.

## Technical Standards

The following technical constraints apply to this project:

- **Language**: Python 3.11+ (backend), TypeScript (frontend)
- **Framework**: FastAPI (backend REST API), Vue 3 (frontend SPA)
- **ORM**: SQLAlchemy 2.x with Alembic for database migrations
- **Build**: pyproject.toml (PEP 621) with pip/uv dependency management
- **Database**: MySQL 5.x and Oracle 11g compatibility required for all DDL/DML
- **Logging**: structlog with JSON-formatted structured logs; log levels MUST be appropriate
  (DEBUG for development, INFO for key events, WARN for recoverable issues, ERROR
  for failures requiring attention)
- **API Documentation**: FastAPI auto-generated OpenAPI/Swagger docs on all REST endpoints

## Development Workflow

- **Branch strategy**: Feature branches MUST be created for each specification.
  Branch naming follows the convention defined in `.specify/extensions/`.
- **Code review**: All changes MUST be reviewed before merging. Reviewers MUST verify
  compliance with all three Core Principles.
- **Commit discipline**: Commits MUST be atomic and well-described. Commit messages
  SHOULD reference relevant specification or issue identifiers.
- **Definition of Done**: A feature is complete when:
  1. All tests pass (TDD cycle completed)
  2. Code review approved
  3. Key comments present per Principle III
  4. Readability standards met per Principle II
  5. Swagger documentation updated (if applicable)

## Governance

This constitution supersedes all other development practices and conventions for this
project. Where a practice conflicts with a constitutional principle, the constitution
takes precedence.

- **Amendment procedure**: Changes to this constitution require a documented proposal,
  review by the project lead, and approval. Amendments MUST include a migration plan
  if they affect existing code or workflows.
- **Versioning**: Constitution versions follow Semantic Versioning (MAJOR.MINOR.PATCH):
  - MAJOR: Backward-incompatible governance or principle removals/redefinitions.
  - MINOR: New principle/section added or materially expanded guidance.
  - PATCH: Clarifications, wording, typo fixes, non-semantic refinements.
- **Compliance review**: Every feature specification MUST include a Constitution Check
  section (see plan-template.md). The implementing team MUST verify compliance at each
  phase gate (Plan → Tasks → Implementation → Review).
- **Runtime guidance**: Refer to `CLAUDE.md` for agent-specific development guidance
  and to `boss2000/platform/README.md` for platform-specific technical documentation.

**Version**: 1.0.0 | **Ratified**: 2026-07-18 | **Last Amended**: 2026-07-18
