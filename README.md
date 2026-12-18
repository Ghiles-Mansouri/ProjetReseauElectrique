# Optimisation d'un réseau électrique (Java)

Application Java en ligne de commande qui simule la distribution d'électricité dans un réseau local et cherche automatiquement la meilleure répartition des maisons entre les générateurs.

Projet réalisé en binôme : MANSOURI Ghiles et KAGHOUCHE Mohamed Adib.

## Le problème

- Un **générateur** a une capacité en kW.
- Une **maison** a une consommation : `BASSE` (10 kW), `NORMAL` (20 kW) ou `FORTE` (40 kW).
- Chaque maison est connectée à **un seul** générateur.
- Le **coût** d'un réseau vaut `dispersion + P × surcharge totale`. La dispersion mesure le déséquilibre de charge entre générateurs (somme des écarts à la moyenne des taux d'utilisation), et `P` est la sévérité de pénalisation des surcharges (10 par défaut).

Objectif : trouver l'affectation maisons → générateurs de coût minimal.

## Algorithme

Recherche locale de type **hill climbing avec redémarrages aléatoires** (`AlgoOptimisation`) :

1. Chaque redémarrage part d'une copie du réseau avec des connexions tirées au hasard.
2. Pour chaque maison, on teste son raccordement à un autre générateur et on garde le changement s'il réduit le coût. Sinon, l'ancienne connexion est rétablie (ce qui évite de copier le réseau à chaque voisin testé).
3. Un redémarrage s'arrête après 100 cycles consécutifs sans amélioration (`MAX_CYCLES_SANS_AMELIORATION`).
4. Après 10 redémarrages (`NB_REDEMARRAGES`), le réseau de coût le plus bas est conservé.

Les redémarrages répondent au défaut du hill climbing simple, qui reste bloqué dans un optimum local. Le résultat peut varier d'une exécution à l'autre, puisque le point de départ est aléatoire.

## Utilisation

Les sources sont encodées en Windows-1252 (projet Eclipse), d'où l'option `-encoding`.

```bash
javac -encoding Cp1252 -d bin -sourcepath src src/application/Main.java

# Mode manuel : construction du réseau par menus
java -cp bin application.Main

# Mode automatique : fichier d'instance + sévérité de pénalisation
java -cp bin application.Main Fichier/Save.txt 10.0
```

Avec un seul argument, ou plus de deux, le programme affiche une erreur.

### Format d'une instance

Les générateurs d'abord, puis les maisons, puis les connexions. Chaque ligne se termine par un point et les noms sont alphanumériques.

```
generateur(gen1,60).
maison(maison1,NORMAL).
connexion(gen1,maison1).
```

## Robustesse et tests

- Trois exceptions personnalisées : `AlphanumeriqueException` (nom invalide), `CapaciteInvalideException` (capacité invalide) et `ConsommationInvalideException` (type de consommation inconnu).
- Lecture d'un fichier avec contrôle de la syntaxe, de l'ordre des éléments et des références des connexions.
- 48 tests JUnit 5 répartis dans 8 classes de test (dossier `test/`, qui reprend les packages de `src/`). Le projet est un projet Eclipse (JDK 17, JUnit 5).

## Structure du dépôt

```
src/
  modele/        Maison, Generateur, Reseau, TypeConsommation
  io/            Parser (lecture), Sauvegarder (écriture)
  algorithme/    AlgoOptimisation
  application/   Main, Programme (menus en console)
  exception/     exceptions personnalisées
test/            tests JUnit 5 (mêmes packages)
Fichier/         exemple d'instance sauvegardée
```

## Limites connues

- Interface en console : l'affichage de certains messages d'erreur peut apparaître légèrement décalé à cause du tampon du `Scanner`.
- L'algorithme est heuristique : il ne garantit pas l'optimum global.
