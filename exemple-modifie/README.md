# Patron Adapter - Exemple modifié (Cercle)

## Le but du patron

- Convertir l'interface d'une classe qui existe en une autre interface, celle qu'attend le client.
- Fournir une interface à une classe pour répondre au besoin du client.
- Permettre à des classes dont les interfaces sont incompatibles de travailler ensemble.

## Le problème

Le client (`App`) attend l'interface `Icarre` avec `Aire()` et `Perimetre()`.

La classe `Cercle` existe déjà, mais son interface est différente :

| Le client attend (`Icarre`) | `Cercle` propose |
|---|---|
| `Aire()` | `Surface()` |
| `Perimetre()` | `Circonference()` |

Le client ne peut donc pas utiliser `Cercle` directement.

## La solution : l'adaptateur `AdaptCercle`

```
App  --->  Icarre  <---  AdaptCercle  --->  Cercle
(client)   (cible)       (adaptateur)       (adapté)
```

1. `AdaptCercle` implémente `Icarre`, donc le client peut l'utiliser comme un `Icarre`.
2. `AdaptCercle` reçoit un `Cercle` dans son constructeur et le garde en attribut.
3. Il traduit chaque appel :

```
App appelle adaptCercle.Aire()
  -> AdaptCercle.Aire() appelle cercle.Surface()
  -> le résultat revient à App
```

On n'a pas modifié `Cercle` : l'adaptateur fait le lien entre ce que le client attend et ce que la classe propose. Le rectangle et le trapèze fonctionnent de la même façon (voir l'exemple du cours).
