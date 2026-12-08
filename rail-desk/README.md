# Железнодорожная касса

Модуль 4, вариант 4. Приложение показывает расписание, позволяет добавлять рейсы
и менять сведения в карточках. Расписание отсортировано по времени отправления.

## Среда

JDK 17, Maven 3.9.9, Eclipse GlassFish 7.0.25, PostgreSQL 16, pgJDBC 42.7.8.
Проект можно открыть в Apache NetBeans 25 через File → Open Project.

## PostgreSQL

Создать локальную роль и базу от имени администратора PostgreSQL.

~~~sql
CREATE ROLE railuser LOGIN PASSWORD 'rail_local';
CREATE DATABASE rail_desk OWNER railuser;
~~~

Команды из каталога с pom.xml:

~~~sh
psql -h 127.0.0.1 -p 55432 -U railuser -d rail_desk -v ON_ERROR_STOP=1 -f db/01_schema.sql -f db/02_seed.sql
mvn clean package
~~~

Если PostgreSQL слушает порт 5432, заменить 55432 в psql и в свойствах пула.
Тестовые рейсы из 02_seed.sql добавляются в пустую таблицу. Значения времени,
числа мест и цены в приложении редактируются вручную.

## GlassFish

Копировать postgresql-42.7.8.jar в glassfish/domains/domain1/lib до запуска домена.
Следующие команды выполняются из каталога проекта. В Windows используется
asadmin.bat.

~~~sh
asadmin start-domain domain1
asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --steadypoolsize 2 --maxpoolsize 8 --property "serverName=127.0.0.1:portNumber=55432:databaseName=rail_desk:user=railuser:password=rail_local" RailPool
asadmin create-jdbc-resource --connectionpoolid RailPool jdbc/RailDesk
asadmin ping-connection-pool RailPool
asadmin deploy --precompilejsp=true --name rail-desk --contextroot rail-desk target/rail-desk.war
~~~

При повторном развёртывании добавить --force=true к команде deploy. Готовый
архив находится в build/rail-desk.war. Если используется готовый WAR, указать
путь build/rail-desk.war в последней команде. В build/jsp приложены классы и
Java-листинги, полученные при компиляции JSP на GlassFish.

Адрес: http://localhost:8080/rail-desk/departures
