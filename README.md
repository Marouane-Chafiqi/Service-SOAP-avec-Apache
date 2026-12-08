# Service SOAP avec Apache CXF

Dans ce TP, j’ai créé un petit service web SOAP en Java. Il sait faire deux choses :

- **SayHello** : on envoie un nom, il répond « Bonjour, … »
- **FindPerson** : on envoie un identifiant, il renvoie une personne (fictive, pour le test)

Il existe en deux versions : une **libre** et une **sécurisée** par nom d’utilisateur et mot de passe (WS-Security UsernameToken).

## Outils utilisés

Java (JDK 22, projet compilé en Java 17), Maven, Apache CXF, JAXB, IntelliJ IDEA et SoapUI.

## Comment lancer le projet

1. Ouvrir le dossier dans IntelliJ et attendre le chargement de Maven.
2. Lancer `MainServer` et attendre le message `Serveur pret`.
3. Sans arrêter le serveur, lancer `ClientDemo` puis `SecureClientDemo`.

| Version | WSDL |
|---|---|
| Libre | http://localhost:8080/services/hello?wsdl |
| Sécurisée | http://localhost:8080/services/hello-secure?wsdl |

Identifiants de test : `student` / `secret123`

## Organisation du code

- `api` : ce que le service propose
- `impl` : ce qu’il fait réellement
- `model` : la classe `Person`
- `security` : la vérification du mot de passe
- `client` : les deux programmes qui appellent le service

## Screenshots

<img width="947" height="140" alt="Capture d&#39;écran 2026-12-08 201033" src="https://github.com/user-attachments/assets/61effe45-3d6b-4a62-98e5-0fc2af95dea7" />
<img width="890" height="177" alt="Capture d&#39;écran 2026-12-08 201106" src="https://github.com/user-attachments/assets/cd47fb35-2d13-486b-a186-c0a65efc35be" />
<img width="1270" height="658" alt="Capture d&#39;écran 2026-12-08 201212" src="https://github.com/user-attachments/assets/6fd770bc-1b8d-40a0-9229-d08942790cf7" />
<img width="1099" height="524" alt="Capture d&#39;écran 2026-12-08 201300" src="https://github.com/user-attachments/assets/8228b5fe-7b1d-4887-8772-8141937df99d" />
<img width="1066" height="619" alt="Capture d&#39;écran 2026-12-08 201316" src="https://github.com/user-attachments/assets/ca28a76a-62f1-497e-8444-e733537d6cfb" />
<img width="344" height="449" alt="Capture d&#39;écran 2026-12-08 201406" src="https://github.com/user-attachments/assets/5e7f71df-78cf-4aaf-94f1-b48a1e74b3f5" />
<img width="1217" height="539" alt="Capture d&#39;écran 2026-12-08 201446" src="https://github.com/user-attachments/assets/a4fa1acd-1a25-4c04-9016-d62fc30856ed" />
<img width="929" height="491" alt="Capture d&#39;écran 2026-12-08 201501" src="https://github.com/user-attachments/assets/00b91eb1-b32f-4176-91fa-e46dffb3a928" />
<img width="970" height="514" alt="Capture d&#39;écran 2026-12-08 201552" src="https://github.com/user-attachments/assets/17b461df-7007-4843-be60-f747586a397c" />
<img width="898" height="466" alt="Capture d&#39;écran 2026-12-08 201737" src="https://github.com/user-attachments/assets/27c18c14-96fa-430a-861a-d07d46b29739" />
<img width="1241" height="664" alt="Capture d&#39;écran 2026-12-08 201943" src="https://github.com/user-attachments/assets/9899f38f-e710-4b21-b466-aacf5f2d807d" />
<img width="929" height="529" alt="Capture d&#39;écran 2026-12-08 202035" src="https://github.com/user-attachments/assets/21ecaae2-ee68-4394-b102-752ac65ac613" />
<img width="464" height="639" alt="Capture d&#39;écran 2026-12-08 200847" src="https://github.com/user-attachments/assets/0753fccd-d06d-4ff3-a47d-57b3e7cea43a" />



## Ce que j’ai retenu

Le WSDL décrit le service, JAXB transforme les objets Java en XML, et WS-Security permet de refuser un appel sans identifiants. Ici le mot de passe circule en clair : dans un vrai projet, il faudrait au minimum utiliser HTTPS.
