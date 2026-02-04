Feature: Gestion des utilisateurs

  Background: Authntification et navigation page Admin
    Given l'utilisateur est sur la page de connexion
    When il saisit le login "Admin" et le mot de passe "admin123"
    Then il est redirigé vers la page d'accueil
    And je clique sur l'onglet "Admin"

  @admin
  Scenario: Ajout d'un utilisateur
    Given je clique sur le bouton "Add" pour ajouter un utilisateur
    When je renseigne les champs pour la création d'un utilisateur avec les informations suivantes
      | Username         | rary_tres_amigos |
      | Password         | Test@1234 |
      | Confirm Password | Test@1234 |
    And je selectionne les valeurs suivantes dans les listes déroulantes
      | User Role | ESS     |
      | Status    | Enabled |
    And je selectionne le nom de l'employé "Marko Markovic"
    And je clique sur le bouton "Save" pour sauvegarder l'utilisateur
    And je reviens sur la page Admin en cliquant sur l'onglet "Admin"

  @modification
  Scenario: Modifier les informations d'un utilisateur
    Given je recherche l'utilisateur "rary_tres_amigos"
    When je clique sur l'utilisateur "rary_tres_amigos"
    And je modifie les champs utilisateur avec les informations suivantes
      | Username | passione_dautom |
    And je selectionne les valeurs suivantes dans les listes déroulantes
      | User Role | Admin |
      | Status | Disabled |
    And je clique sur le bouton "Save" pour sauvegarder l'utilisateur modifié


  @suppresion
  Scenario: Supprimer l'utilisateur et vérifier qu'il a été supprimé
    Given je recherche l'utilisateur "rary_tres_amigos"
    When je clique sur l'utilisateur "rary_tres_amigos"
    And je clique sur le bouton "poubelle" de l'utilisateur choisi
    And je clique sur le bouton "Yes, Delete" pour supprimer l'utilisateur




  @dashboard
  Scenario: Ajout d'un utilisateur
    Given je clique sur l'onglet "Dashboard"


