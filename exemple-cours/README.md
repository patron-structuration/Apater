# Patron Adapter - Exemple du cours

## Le but du patron

- Convertir l'interface d'une classe qui existe en une autre interface, celle qu'attend le client.
- Fournir une interface à une classe pour répondre au besoin du client.
- Permettre à des classes dont les interfaces sont incompatibles de travailler ensemble.

## Les rôles dans l'exemple

| Rôle | Classe | Explication |
|---|---|---|
| Client | `App` | Veut des figures qui ont `Aire()` et `Perimetre()` |
| Cible | `Icarre` | L'interface attendue par le client |
| Adapté | `Rectangle`, `Trapeze` | Classes qui existent déjà mais n'implémentent pas `Icarre` |
| Adaptateur | `AdaptRectangle`, `AdaptTrapeze` | Implémentent `Icarre` et contiennent l'adapté |

`Carre` implémente directement `Icarre` : il n'a pas besoin d'adaptateur.

## Comment ça fonctionne

```
App  --->  Icarre  <---  AdaptRectangle  --->  Rectangle
(client)   (cible)       (adaptateur)          (adapté)
```

1. L'adaptateur implémente `Icarre`, donc le client peut l'utiliser comme un `Icarre`.
2. L'adaptateur reçoit l'objet adapté dans son constructeur et le garde en attribut.
3. Quand le client appelle `Aire()` sur l'adaptateur, l'adaptateur transmet l'appel à l'adapté.

```
App appelle adaptRectangle.Aire()
  -> AdaptRectangle.Aire() appelle rectangle.Aire()
  -> le résultat revient à App
```

On n'a modifié ni `Rectangle` ni `Trapeze` : c'est l'adaptateur qui fait le lien.
