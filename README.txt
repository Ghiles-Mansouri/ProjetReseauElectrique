°Membres de groupe : 
  -MANSOURI Ghiles
  -KAGHOUCHE Mohamed Adib

°Présentation du projet : 
Ceci est une application Java qui simule et optimise la distribution d'électricité au sein d'un réseau local. 
Pour ce faire, le programme gère des générateurs, des maisons et les connexions entre ces deux entités, afin de proposer une solution de répartition optimale et efficace.

°Architecture du projet :
Le code est orgnanisé en quatre packages dinstincts : 
1) modele : Contient les classes métiers (Maison, Generateur, Reseau)
2) io : Gère les entrées sorties.
3) algorithme : Algorithme implémenter pour trouver l'instance optimale du réseau
4) application : Gère la logique et l'interface textuelle utilisateur


°Scénario d'execution : 
-L'utilisateur a le choix de spécifier au programme un fichier contenant une instance du réseau (à condition de respecter les contraintes syntaxiques) ainsi qu'une sévérité de pénalisation dans la ligne de commande. 
-Dans ce cas, il sera dirigé directement vers le menu de la résolution automatique.
-Dans le cas où l'utilisateur spécifie un seul argument ou plus de deux arguments (>2), le programme retourne une erreur et bascule en mode manuel.
-Si l'utilisateur ne spécifie aucun argument, il sera dirigé directement vers le Menu 1 (construction manuelle du réseau). Lorsque l'utilisateur a fini de construire son réseau et a respecté les contraintes posées (au moins un générateur, une maison, et chaque maison connectée à un seul générateur), il sera ensuite dirigé vers le menu de la résolution automatique.
-Sinon, le Menu 1 réapparaîtra jusqu'à ce que le réseau soit corrigé et complet.


°Compilation : 
javac application/*.java io/*.java modele/*.java algorithme/*.java


°Exemple d'execution sans arguments : 
java application.Main

°Exemple d'execution avec arguments :
java application.Main instance.txt 10.0

java application.Main instance.txt -> erreur
java application.Main 10.0 -> erreur



