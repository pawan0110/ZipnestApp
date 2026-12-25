# ZipNest (Java 17+, JDBC, PostgreSQL, Maven)
Flow: test (main) -> bo -> dao -> dao.jdbc -> database.

1. Database: zipnestDB (load src/main/resources/zipnestDB.sql once).
2. Set the environment variable DB_PASSWORD, then restart Eclipse.
3. Run test/CrudTest.java or test/ShowUsers.java.
4. Build: mvn clean package. Jenkins uses the Jenkinsfile.
