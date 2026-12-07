# Changelog — Crédit

Toutes les évolutions notables de ce dépôt sont documentées dans ce fichier,
régénéré automatiquement par [git-cliff](https://git-cliff.org/) à partir des
messages de commit ([Conventional Commits](https://www.conventionalcommits.org/fr/),
voir `CONTRIBUTING.md`). Pour le résumé rédigé à la main par version
(type de release, rétro-compatibilité), voir `release-note.md`.

## [0.0.3] - 2026-12-07

### Autres

- Reprise du developpement : 0.0.3-SNAPSHOT (317cbac)

- Release 0.0.3 (28c9542)


### Corrigé

- Resoudre aussi le ${revision} du pom.xml source avant publication (649a967)


### Divers

- Met a jour version-suggestion.json (REL-050) [skip ci] (1369561)

- Met a jour version-suggestion.json (REL-050) [skip ci] (04369e7)

- Met a jour version-suggestion.json (REL-050) [skip ci] (031bf96)


### Documentation

- Met a jour CHANGELOG.md (v0.0.2) [skip ci] (7344601)

- Ajouter la section 0.0.3 (f4de049)


## [0.0.2] - 2026-12-07

### Autres

- Silo Crédit : SRS/IRS et bump 0.0.2-SNAPSHOT (8805437)

- Factoriser le numéro de version du dépôt (965485f)

- Release 0.0.2 (07fba1b)


### Build

- Ajoute la configuration git-cliff (REL-040) (4c42e9d)

- Ajoute le script de suggestion de version (REL-050) (23336b4)

- Active le rapport XML japicmp necessaire a la suggestion (REL-050) (e65f7a7)


### Corrigé

- Committer CHANGELOG.md et version-suggestion.json des leur premiere generation (0e54eb1)

- Accorder les droits d'ecriture au job build pour le push sur main (07ed392)


### Divers

- Met a jour version-suggestion.json (REL-050) [skip ci] (5838ef0)


### Documentation

- Documente la convention Conventional Commits (REL-020) (7a36324)


### Intégration continue

- Valide les messages de commit sur les pull requests (REL-020) (aa1c06d)

- Active japicmp (comparaison API binaire a la derniere version publiee, REL-030) (3b0d6dd)

- Genere et publie CHANGELOG.md a chaque release (REL-040) (07ae3ef)

- Calcule et publie la suggestion de version a chaque merge sur main (REL-050) (5c70e10)


## [0.0.1] - 2026-11-07

### Autres

- Séparer API et cœur pour le silo Crédit (59a46e9)

- Persistance Crédit dans son silo (lot A) (11d789b)

- SILO-214 (lot B) : le silo Crédit écrit directement dans credit_loan (JpaLoanStore) (a212122)

- R-01 lot A (24-backlog-reste-a-faire.md) : cablage Liquibase inactif (2b765f6)

- Patch R-01 après suppression de la base (126e614)

- Fix CI - 2 (383e988)

- Fix CI - 3 (5ceb4b9)

- Fix CI - 5 (864aec1)

- Intégration du patch R-02 (dfee20c)

- TEMP Commit en attente de création du dépôt credit (7f16e53)

- Etape 5 - Extraction silo credit : structure autonome silos/credit, POM domain-credit 0.0.1-SNAPSHOT, BOM et reactor decouple (53eb59d)

- Fix CI et publication sur github packages (d4a6db9)

- Apply patch: myfamilybudget-domain-credit-0001-ci-release-workflow.patch via AutoPatcher (bc8376e)

- Ajout d'une section sur le processus de release dans le readme (7546f3f)

- Ajout d'une section sur le processus de release dans le readme (36113e2)

- Release 0.0.1 (ecdef49)


<!-- genere automatiquement par git-cliff, ne pas editer a la main -->
