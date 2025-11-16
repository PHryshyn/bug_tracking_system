Used Configuration:
Java: 17
Maven: 3.8+
Tomcat: 10.1+
Docker

Installation guide for using in docker container:
// MySQL installation
1. Install mySql to docker
docker pull mysql:latest

2. To create a mySql containger
docker run --name _Enter_Containter_Name_ \
    -e MYSQL_ROOT_PASSWORD=_Enter_Root_Password \
    -e MYSQL_DATABASE=_Enter_Database_ \
    -e MYSQL_USER=_Enter_User_ \
    -e MYSQL_PASSWORD=_Enter_Password_ \
    -p 3306:3306 \
    -d mysql:latest

3. To connect to mySql instance
docker exec -it _Enter_Containter_Name_ bash

4. To stop instance docker stop test-mysql
docker stop _Enter_Containter_Name_

5. To restart
$ docker run -d --name _Enter_Containter_Name_ \
    -e MYSQL_ROOT_PASSWORD=strong_password \
    -p 3306:3306 \
    -d mysql:latest

6. Setup initial DB
Connect to mySQL DB and apply scripts from src/main/resources/dbscripts
  a) Create schemas using schemas.sql
  b) Load initial data data.sql


// Application installation
1. Update next db properties in src/main/resources/database.properties
jdbc.url
jdbc.username
jdbc.password
by setting up data from running mySql instance or using env variables


2. build war of the application (you can use bash or console)
by running next maven command in root of the project
mvn clean package

3. build docker image (in root of the project)
docker build -t bugtracker:latest -f Dockerfile --build-arg WAR_FILENAME=/target/BugTrackingSystem.war .

where WAR_FILENAME - path to target war

3. Run docker container
docker run -d \
  --name _Enter_Container_Name \
  -p 8080:8080 \
  bugtracker:latest



FAQ:
1. If you cannot to establish connection between DB and application containers do next:
  a) Remove both containers
  b) Execute next command
    docker network create appnet
  c) Execute mySql guide step 2 with adding ( --network appnet \)
    docker run --name _Enter_Containter_Name_ \
     --network appnet \
      -e MYSQL_ROOT_PASSWORD=_Enter_Root_Password \
      -e MYSQL_DATABASE=_Enter_Database_ \
      -e MYSQL_USER=_Enter_User_ \
      -e MYSQL_PASSWORD=_Enter_Password_ \
      -p 3306:3306 \
      -d mysql:latest
  d) Follow next steps guide for my SQl
  e) Run application container with parameter ( --network appnet \)
    docker run -d \
      --name _Enter_Container_Name_ \
      --network appnet \
      -p 8080:8080 \
      bugtracker:latest
