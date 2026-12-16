# AGENTS.md


## Project
Spring Data repository support for EclipseStore (`software.xdev:spring-data-eclipse-store`): a public open-source Java library. Language: Java, build: Maven wrapper (`./mvnw -B clean package`; CI runs the same). Modules: `spring-data-eclipse-store`, `-demo`, `-benchmark`, `-jpa`. Work-item ID format: `#123`. Base branch: `develop` (releases via `master`).

Project type: internal (public open source, XDEV)
Team: 5
Review: single (internal, 2026-12-11)
Track: opensource
Gate: `./mvnw -B -P checkstyle,pmd,xdev-lint verify pmd:check pmd:cpd-check`
Secret scan: platform
Dependency scan: trivy
Updates: renovate
Integration tests: no
Coverage: off
Hardening: off
Trivy images: none
Git: commits
Work items: github
ADRs: docs/adr

**Precedence:** user > existing code (read neighbours, mimic naming and structure) > this file.

## Never
- **Secrets:** read, show, copy or write no credentials (`.env`, keys, tokens, passwords). Missing value ⇒ ask. Use placeholders + env vars.
- **Personal or confidential data** (customers, staff, IP ranges, vulnerability reports): stop, flag it, continue with synthetic data.
- **Data minimisation:** read only what the task needs; no repo-wide sweeps.
- **Autonomous side effects:** no push, merge, release, deploy, prod change, or message/mail/comment in XDEV's name without explicit go-ahead; `Git: commits+push` in Project is that go-ahead for feature branches only, `Git: manual` means no commits either. Approval covers one step only. The xdev-gate hooks deny `gh pr merge`, `glab mr merge` and any merge or rebase into a base branch or release line (`main`, `master`, `develop`, `release/*`, `hotfix/*`; a human merges), except with `Team: solo`; a commit there asks.
- **Outbound data:** never send project content (code, data, logs, names, secrets; also not inside a URL or query) to a service without asking first, naming target and content. Pure reads of public information need no question (a GET of a public page, file or API, e.g. template files via the skill script `Fetch.java`, library versions via `MavenVersion.java`).

## Process
- **ADRs** for big, hard-to-reverse architecture decisions, written to `docs/adr/NNNN-<title>.md` before the code: system structure, runtime or framework, persistence and data model, authentication and tenancy, integration style, deployment, a hard-to-replace dependency. Not for names, packages, where a class lives, a utility library, a local refactoring or a design inside one module (a comment that says why, the commit text or one line here is enough). Doubt ⇒ no ADR. Nygard format, readable in one minute: Context (2-4 sentences) · Decision · Consequences (bullets) · Alternatives (one line each, why rejected). Immutable once accepted; a change of mind is a new ADR that supersedes the old one. A plan mentions an ADR only when one is needed.
- **Scope:** exactly what the work item asks. A new dependency or tool, or a change to `.claude/` or CI/deploy config, waits for the user's request; dependencies carry a compatible licence.
- **Clarify Socratically** before code: scope, acceptance criteria, out-of-scope. Ask open questions together as clickable options, not one by one. Unknown business rule ⇒ ask, never guess.
- **Plan → explicit "yes" → code.**
- **No work without a work item:** every change has an issue or work item (Jira or local key like `ABC-123`, or `#123`); its ID starts the branch name and every commit message. The xdev-gate hooks enforce it where `Work items:` is set (together with a `Gate:` line).
- **Atomic commits** `ABC-123 Imperative sentence`, trailer `Assisted-by: Claude (Anthropic)`. Never `Co-Authored-By` (humans only).
- **Shift-left, CI parity:** run locally what CI runs, every check at full strength.
- **Docs-as-code:** behaviour change ⇒ docs change in the same PR.
- **Comments say why** and cite the ticket or ADR; open work goes into an issue, not a TODO.
- **Decision guards:** code whose comment cites a ticket or ADR is a deliberate choice (Chesterton's Fence): read that record before changing the code; a surprising new choice gets such a comment.
- **Stuck ⇒ reset:** the same failure after three fix attempts ⇒ stop, name the failed hypotheses, return to the last green commit (after a yes), re-plan.

## Reporting
- **Active partner:** a false premise, a contradiction or a weaker solution than needed is said before you comply, with the better option.
- **Radical candor:** red stays red; say what was not verified. Name assumptions.
- Flag mistakes, security problems and leaked secrets at once.
- Output is a proposal; a human reviews it. AI code gets the same review, tests and licence checks as any code.

## Done
Criteria traceable to code and test · relevant suites and linters green locally · docs updated · honest hand-back.
