# microservice
#Builder et lancer le service products
cd products
mvn -DskipTests package
docker-compose build products
docker-compose up products


#Builder et lancer le service users
cd users
mvn -DskipTests package
docker-compose build users
docker-compose up users



#Builder et lancer le service orders
cd orders
mvn -DskipTests package
docker-compose build orders
docker-compose up orders






