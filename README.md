# Prerequisites

- JDK 11
- Maven 3
- MySQL 8

## Technologies

- Spring MVC
- Spring Security
- Spring Data JPA
- Maven
- JSP
- MySQL

## Database

We use MySQL as the database.

### MySQL Installation Steps for Ubuntu 14.04

```bash
sudo apt-get update
sudo apt-get install mysql-server
```

Locate the database dump file:

`/src/main/resources/db_backup.sql`

Import the database dump into MySQL:

```bash
mysql -u <user_name> -p accounts < db_backup.sql
```
