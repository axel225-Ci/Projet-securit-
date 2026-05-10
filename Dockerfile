# 1. Utiliser une image Java 21 allégée (Alpine)
FROM eclipse-temurin:21-jdk-alpine

# 2. Définir le dossier de travail à l'intérieur du conteneur
WORKDIR /app

# 3. Copier notre code source Java dans le conteneur
COPY validator-service/ValidatorServer.java .

# 4. Copier notre dossier lib contenant le fichier zxcvbn4j.jar
COPY validator-service/lib/ lib/

# 5. Compiler le code en précisant où se trouve la bibliothèque externe
# Le flag -cp (classpath) dit "Cherche les dépendances dans le dossier lib"
RUN javac -cp ".:lib/*" ValidatorServer.java

# 6. Ouvrir le port 8080 pour la communication HTTP
EXPOSE 8080

# 7. La commande exécutée quand le conteneur démarre
# On doit à nouveau préciser le classpath pour l'exécution
CMD ["java", "-cp", ".:lib/*", "ValidatorServer"]