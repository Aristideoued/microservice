# Utiliser JDK 17 léger
FROM eclipse-temurin:17-jdk-alpine

# Répertoire de travail
WORKDIR /app

# Variable pour le JAR à copier
ARG JAR_FILE=target/*.jar

# Copier le JAR dans le conteneur
COPY ${JAR_FILE} app.jar

# Exposer le port (optionnel, mais utile pour documentation)
EXPOSE 8003  
# change selon le service : 8002=products, 8001=users, 8003=orders

# Lancer le JAR
ENTRYPOINT ["java","-jar","/app/app.jar"]
