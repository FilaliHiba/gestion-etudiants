# language: fr
@ui
Fonctionnalité: Gestion des étudiants via l'interface web

  Contexte:
    Soit aucun étudiant n'est enregistré

  Scénario: Ajouter un étudiant depuis le formulaire
    Quand j'ouvre la page des étudiants
    Et je saisis "Sara Alaoui" et "sara@univ.ma" puis je clique sur Ajouter
    Alors la liste affichée contient "Sara Alaoui (sara@univ.ma)"

  Scénario: Afficher une erreur si le nom est vide
    Quand j'ouvre la page des étudiants
    Et je saisis "" et "anonyme@univ.ma" puis je clique sur Ajouter
    Alors le message affiché est "Le nom est obligatoire"
