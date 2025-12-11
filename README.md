What is a ServiceApp?

A ServiceApp is a vertical slice of the platform that owns a specific business capability end-to-end. It bundles:
	•	A UI module (micro-frontend)
	•	One or more backend services (BFF + domain service)
	•	Its own data model and storage
	•	Integration contracts (APIs + events) with the rest of the platform

It’s independently deployable, but still follows shared platform standards (auth, logging, observability, infra).

⸻

Shape of a ServiceApp

Each ServiceApp typically has three layers:
	1.	Micro-frontend
A React (or Vue) module that plugs into the main console. The shell app handles global concerns (auth, layout, navigation), and the ServiceApp UI owns its screens and behavior:
	•	Domain-specific pages (e.g., user list/detail, role assignment)
	•	Calls into the BFF or domain API (REST/GraphQL)
	•	Uses the shared design system
	2.	Backend-for-Frontend (BFF)
An API tailored for the UI:
	•	Aggregates and shapes data for the front-end (search, filters, pagination)
	•	Hides internal service boundaries and joins
	•	Enforces authorization and guards UI-specific workflows
Early on, this can be the same process as the domain service; later you can split it if the platform grows.
	3.	Domain Service
A Spring Boot service that owns the business logic and data for that capability:
	•	Exposes REST/OpenAPI (and optionally GraphQL) for other services
	•	Uses its own Postgres schema (no shared DB)
	•	Integrates with the central IdP (OIDC/JWT) for identity
	•	Emits domain events (e.g., UserCreated, RoleAssigned) on an internal bus (SNS/SQS/EventBridge/Kafka)

⸻

Platform integration & infrastructure

All ServiceApps plug into the same platform building blocks:
	•	Identity & Access
	•	Auth via a central IdP (Okta/Cognito/Keycloak/Azure AD)
	•	Service trusts JWTs and enforces authorization via roles/permissions and tenant scoping
	•	Deployment
	•	Built as Docker images
	•	Deployed to EKS (one or more namespaces per environment)
	•	Fronted by an ingress (ALB / NGINX / API Gateway)
	•	Config via ConfigMaps + Secrets / external-secrets + Secrets Manager
	•	Horizontal Pod Autoscaling based on CPU/latency
	•	Cross-cutting concerns
	•	Audit logging: every change to users/roles/etc. written to append-only audit storage and/or log index
	•	Multi-tenancy: tenant enforced in the service layer, not just the UI
	•	Observability: structured logs, metrics, and traces using OpenTelemetry, CloudWatch, and whatever APM you standardize on

⸻

In-short

“In our platform, a ServiceApp is a domain-aligned vertical slice — UI, API, and data — deployed as its own service on EKS, integrated via shared auth, events, and observability, so teams can evolve each business capability independently without breaking platform coherence.”