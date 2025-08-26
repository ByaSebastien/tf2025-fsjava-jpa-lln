est# Exercice : Implémentation JPA pour la Gestion d'un Aéroport (Phase Initiale)

**Contexte :**

Pour les besoins de la gestion d'un aéroport, on souhaite mémoriser dans une base de données les informations
nécessaires à la description des faits suivants :

* Chaque avion enregistré à l’aéroport est identifié par un numéro d'immatriculation. On doit également connaître le
  nom, l'adresse et le numéro de téléphone du propriétaire ainsi que l’historique des différentes transactions.
* Chaque avion est d'un certain type, celui-ci étant caractérisé par son nom, le nom du constructeur, la puissance du
  moteur et le nombre de places.
* La maintenance des avions est assurée par les mécaniciens de l'aéroport. Par sécurité, les interventions sont toujours
  effectuées par deux mécaniciens (l'un répare et l'autre vérifie). Pour toute intervention effectuée, on conserve son
  numéro unique, son objet, sa date, sa durée et les deux mécaniciens (avec leur rôle respectif).
* Pour chaque mécanicien on connaît son nom, son adresse, son numéro de téléphone et les types d'avion sur lesquels il
  est habilité à intervenir.
* Un certain nombre de pilotes sont enregistrés auprès de l'aéroport. adresse, son numéro de téléphone, son numéro de
  brevet de pilote et les types d'avion qu'il est habilité à piloter avec le nombre total de vols qu'il a effectué sur
  chacun de ces types d’avion.

**Objectifs de cette phase de l'exercice :**

1. **Conception du Schéma Entité-Association (E-A) Initial :**
    * En vous basant sur la description ci-dessus, créez un diagramme Entité-Association (E-A) simplifié incluant au
      moins les entités **Avion** et **Proprietaire**.
    * Identifiez les attributs pertinents pour chaque entité et définissez les clés primaires.
    * Pour cette phase, ne vous souciez pas encore des relations entre les entités (pas de clés étrangères ni de
      cardinalités).

2. **Création des Entités JPA (Sans Relations) :**
    * Créez un projet Java en utilisant Maven ou Gradle.
    * Ajoutez les dépendances nécessaires pour JPA (Jakarta Persistence API), Hibernate (comme fournisseur JPA) et le
      driver JDBC PostgreSQL.
        * **Documentation JPA :
          ** [Jakarta Persistence API (JPA) Specification](https://jakarta.ee/specifications/persistence/3.1/)
        * **Documentation Hibernate :** [Hibernate ORM Documentation](https://hibernate.org/orm/documentation/)
        * **Documentation PostgreSQL JDBC Driver :
          ** [PostgreSQL JDBC Driver Documentation](https://jdbc.postgresql.org/documentation/)
    * Créez des classes d'entités Java (`@Entity`) correspondant aux entités **Avion** et **Proprietaire** que vous avez
      définies dans votre schéma E-A.
    * Utilisez les annotations JPA (`@Id`, `@Column`, etc.) pour mapper les attributs des entités aux colonnes de
      futures tables. Vous trouverez plus d'informations sur ces annotations dans
      la [documentation JPA](https://jakarta.ee/specifications/persistence/3.1/).
    * **Important :** N'implémentez pas encore les relations entre ces entités (pas d'annotations `@ManyToOne`,
      `@OneToMany`, etc.).

3. **Implémentation du CRUD pour l'Entité `Avion` avec HQL :**
    * Créez une classe DAO (Data Access Object) nommée `AvionDAO`.
    * Dans cette classe, implémentez les opérations CRUD de base (Créer, Lire, Mettre à jour, Supprimer) pour l'entité
      `Avion`.
    * Utilisez l'`EntityManager` pour interagir avec la base de données. La gestion de l'`EntityManagerFactory` et de l'
      `EntityManager` est détaillée dans la [documentation Hibernate](https://hibernate.org/orm/documentation/).
    * Pour les opérations de lecture (Read), y compris la récupération de tous les avions et la recherche par un
      attribut (par exemple, le nom), utilisez le langage de requête Hibernate (HQL) compatible avec JPA. Veillez à
      utiliser les paramètres nommés dans vos requêtes HQL. La syntaxe et les fonctionnalités d'HQL sont expliquées dans
      la [documentation Hibernate](https://hibernate.org/orm/documentation/).
    * Configurez correctement votre fichier `persistence.xml` pour vous connecter à une base de données PostgreSQL.
      Assurez-vous que le dialecte Hibernate approprié est spécifié. Les propriétés de connexion JDBC et le dialecte
      sont décrits dans la [documentation Hibernate](https://hibernate.org/orm/documentation/) et peuvent nécessiter des
      informations spécifiques au [PostgreSQL JDBC Driver](https://jdbc.postgresql.org/documentation/).

**Livrables :**

* Le diagramme Schéma Entité-Association (E-A) simplifié.
* Les classes d'entités Java `Avion` et `Proprietaire` annotées avec JPA.
* La classe `AvionDAO` implémentant les opérations CRUD pour l'entité `Avion` en utilisant HQL.
* Le fichier de configuration `persistence.xml`.

**Contraintes :**

* Utiliser JPA pour la gestion de la persistance.
* Utiliser Hibernate comme fournisseur JPA (voir la [documentation](https://hibernate.org/orm/documentation/)).
* Utiliser le driver JDBC PostgreSQL pour la connexion à la base de données (voir
  la [documentation](https://jdbc.postgresql.org/documentation/)).
* Effectuer les opérations de lecture multiples et la recherche en utilisant HQL (voir
  la [documentation Hibernate](https://hibernate.org/orm/documentation/)).
* Ne pas implémenter les relations entre les entités dans cette phase.

# Correction EA

![Correction de l'EA](img_2.png)

Bon courage \!