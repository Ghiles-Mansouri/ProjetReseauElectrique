                                          |°Membres de groupe :    |
                                          | -MANSOURI Ghiles       | 
                                          | -KAGHOUCHE Mohamed Adib|
                                          |________________________|  
-------------------------
°Présentation du projet :
------------------------- 
Ceci est une application Java qui simule et optimise la distribution d'électricité au sein d'un réseau local. 
Pour ce faire, le programme gère des générateurs, des maisons et les connexions entre ces deux entités, afin de proposer une solution de répartition optimale et efficace.

-------------------------
°Architecture du projet :
-------------------------
Le code est orgnanisé en quatre packages dinstincts : 
1) modele : Contient les classes métiers (Maison, Generateur, Reseau)
2) io : Gère les entrées sorties.
3) algorithme : Algorithme implémenter pour trouver l'instance optimale du réseau
4) application : Gère la logique et l'interface textuelle utilisateur


-----------------------
°Scénario d'execution :
----------------------- 
-L'utilisateur a le choix de spécifier au programme un fichier contenant une instance du réseau (à condition de respecter les contraintes syntaxiques) ainsi qu'une sévérité de pénalisation dans la ligne de commande. 
-Dans ce cas, il sera dirigé directement vers le menu de la résolution automatique.
-Dans le cas où l'utilisateur spécifie un seul argument ou plus de deux arguments (>2), le programme retourne une erreur et bascule en mode manuel.
-Si l'utilisateur ne spécifie aucun argument, il sera dirigé directement vers le Menu 1 (construction manuelle du réseau). Lorsque l'utilisateur a fini de construire son réseau et a respecté les contraintes posées (au moins un générateur, une maison, et chaque maison connectée à un seul générateur), il sera ensuite dirigé vers le menu de la résolution automatique.
-Sinon, le Menu 1 réapparaîtra jusqu'à ce que le réseau soit corrigé et complet.


--------------
°Compilation :
-------------- 
javac application/*.java io/*.java modele/*.java algorithme/*.java


-------------------------------------
°Exemple d'execution sans arguments :
------------------------------------- 
java application.Main

-------------------------------------
°Exemple d'execution avec arguments :
-------------------------------------
java application.Main instance.txt 10.0

java application.Main instance.txt -> erreur
java application.Main 10.0 -> erreur


------------------------------------------
°Explication de l'algorithme implémenter :
------------------------------------------
Notre algorithme est une amélioration de l'algorithme naïf proposé dans le document du projet. L'algorithme proposé initialement est la version la plus pure du Hill Climbing, basée sur la recherche locale aléatoire. Il essaie de trouver la meilleure solution avec des modifications au hasard.
La problématique principale de cet algorithme "naïf" est le fait de rester bloqué dans des optima locaux (solutions sous-optimales).
Pour pallier cela, nous avons amélioré l'algorithme afin qu'il puisse relancer la recherche à chaque fois qu'il se bloque dans une "fausse" bonne solution.
Nous avons ajouté une boucle de redémarrage avec une constante NB_REDEMARRAGE fixée à 10. Ce nombre peut être augmenté, mais il ne faut pas en abuser car l'algorithme risquerait de tourner "dans le vide" (cela dépend fortement de la taille du réseau).
Pourquoi avoir ajouté cette boucle ? Le Hill Climbing est "myope". S'il commence dans une zone de mauvaises solutions, il ne verra jamais la solution parfaite (Coût 0.00) située plus loin.
À chaque redémarrage, on crée une copie propre du réseau et on connecte chaque maison à un générateur choisi totalement au hasard.
Pour chaque redémarrage, l'algorithme descend vers la meilleure solution possible, pour chaque maison, on teste virtuellement ce qui se passerait si on la branchait sur un autre générateur. Si le coût est réduit, on applique le changement immédiatement.
Si après avoir testé toutes les possibilités pour toutes les maisons, aucune amélioration n'est trouvée, on incrémente un compteur. Après K cycles (fixé à 100, selon la taille du réseau), on considère que nous avons atteint le fond. Après les 10 redémarrages effectués, l'algorithme compare les résultats trouvés et ne conserve que celui qui a le coût le plus bas.

-Quelques méthodes pratiques : 
 copierReseau : Permet de repartir d'une structure de données neuve (mais avec les mêmes maisons/générateurs) à chaque tentative sans modifier le réseau d'origine
 randomiserConnexions : Assure que chaque point de départ est différent, couvrant ainsi une plus grande partie de "l'espace des solutions"
 
*Au lieu de copier le réseau pour chaque test de voisin (très lent), on change la connexion, on calcule le coût, et on remet l'ancienne si ce n'est pas meilleur. 
Cela rend l'algorithme extrêmement rapide.

-Paramètres de Configuration :
Ces valeurs peuvent être ajustées dans le code pour des réseaux plus complexes :
•	MAX_CYCLES_SANS_AMELIORATION = 100 : Garantit une convergence stable.
•	NB_REDEMARRAGES = 10 : Équilibre entre qualité de la solution et temps d'exécution.


--------------------------------
°Fonctionnalitées implémentées :
--------------------------------
Toutes les fonctionnalitées décrites dans le document sont bien implémenter dans notre projet, et elles sont toutes fonctionnelles, avec une petite nuance à clarifier concernant l'interface utilisateur (Scanner) :
Il est possible que, lors de l'utilisation des menus, certains affichages d'erreurs apparaissent de manière légèrement désordonnée.
Ce comportement est lié à la gestion du tampon (buffer) de la classe Scanner en Java, notamment lors du mélange entre la lecture de nombres et de texte.

On a fait le choix de conserver cette structure pour privilégier la fluidité de la navigation.
Bien qu'une solution utilisant scanner.nextLine() permettrait de stabiliser l'affichage, elle forcerait l'utilisateur à appuyer sur "Entrée" à chaque étape pour valider les messages de transition.
On a estimé qu'un clic supplémentaire à chaque action serait plus gênant pour l'utilisateur qu'un léger décalage visuel occasionnel.

