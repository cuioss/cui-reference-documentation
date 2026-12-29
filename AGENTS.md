# cui-reference-documentation

Quarkus web application with JSF (MyFaces): the interactive reference documentation of the CUI JSF components, the
Portal UI, the PrimeFaces integration and the Bootstrap elements. Java 25+, parent `de.cuioss:cui-quarkus-parent`.
It is a documentation app, not a secured one: `portal-authentication-mock` always returns an authenticated user with
the role `Master-Administrator`.

## Build

Use the Maven wrapper. CI builds on Java 25 and 27 (`.github/project.yml`).

- Build and test: `./mvnw verify`
- Run locally with hot reload: `./mvnw quarkus:dev`
- One test: `./mvnw test -Dtest=ConfigDocuBeanTest#shouldLoadConfigFiles`
- Pre-commit: `./mvnw clean install -Ppre-commit` rewrites sources (licence headers and every configured OpenRewrite
  recipe, modernisation included, not only formatting): review the diff and commit it

## Code and tests

- A documentation page has three parts: the XHTML page under `src/main/resources/META-INF/resources/documentation/`,
  its backing bean under `de.cuioss.portal.reference.pages`, and a menu item under
  `de.cuioss.portal.reference.portal.navigation.items`, part of the hierarchy that `ReferenceMenuProvider` builds.
- Backing beans are `@Named` CDI beans with an explicit scope and use Lombok.
- `@Priority` of portal beans uses `PortalPriorities.PORTAL_MODULE_LEVEL`.
- Page bean tests extend `AbstractPageBeanTest`; `ModuleConsistencyTest` (a `BaseModuleConsistencyTest`) checks the CDI
  wiring.

## Git workflow

`main` is protected: never push to it directly. Every change reaches it through a pull request and the merge queue,
which squashes.

1. Create a feature branch, commit and push it.
2. Open the pull request: `gh pr create --repo cuioss/cui-reference-documentation --base main --title "<title>" --body "<body>"`
3. Wait for CI and the automated reviews: `gh pr checks --watch`
4. Handle every review comment (`gh api --paginate repos/cuioss/cui-reference-documentation/pulls/<pr-number>/comments`):
   - clearly valid and fixable: fix it, commit, push, reply with what changed and resolve the thread
   - disagreed or out of scope: reply with the reason and resolve the thread
   - not certain: ask the user before acting

   Every comment gets a reply and its thread is resolved.
5. Do not merge or enable auto-merge unless the user explicitly says so; wait for their approval.
6. After the merge: `git checkout main && git pull`

## Releases

Merging a change of `release.current-version` in `.github/project.yml` to `main` publishes a release to Maven Central,
so change that value only as part of a release.
