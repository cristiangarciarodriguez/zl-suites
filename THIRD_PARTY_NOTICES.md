# Avisos de terceros de ZL Suites

Estos avisos se refieren a componentes de terceros. No otorgan una licencia sobre el código propio del proyecto.

## Alcance del inventario

La entrega inicial incluía un JAR ejecutable y una copia previa al empaquetado. Ambos se han excluido del historial preparado para publicación. El inventario se conserva como referencia de aquella distribución. No describe el conjunto actual de dependencias.

Las 69 filas corresponden a los JAR de `BOOT-INF/lib` de ese archivo concreto. Se contrastaron con Maven Central, los POM (incluidos los padres), los manifiestos y los textos de las distribuciones. «Interno» indica que el JAR contiene un archivo de licencia o aviso identificable por su nombre. No acredita por sí solo el cumplimiento. Las fuentes enlazadas son las de las versiones indicadas y se pueden obtener en Maven Central. La revisión no incluye una licencia general para binarios futuros.

Este inventario no autoriza a redistribuir el binario retirado. Cualquier distribución de un ejecutable requiere revisar las versiones que incorpora y facilitar las licencias, las atribuciones y el acceso a las fuentes que correspondan.

## Redistribución

- [Apache 2.0](docs/third-party/Apache-2.0.txt). Incluir la licencia, conservar avisos de autoría y atribuciones pertinentes de NOTICE, e identificar archivos modificados cuando proceda. El cargador y las herramientas de Spring Boot se distribuyen bajo esta licencia.
- MIT y BSD. Conservar el copyright, las condiciones y la exención de responsabilidad. En las variantes de tres cláusulas también se prohíbe sugerir respaldo del titular. Conservar los textos MIT de SLF4J dentro de sus JAR.
- [EPL 2.0](docs/third-party/EPL-2.0.txt). Para componentes distribuidos bajo esta opción se informa de la disponibilidad de su código fuente bajo EPL mediante las rutas de la tabla. Conservar las condiciones, avisos y garantías exigidos al redistribuir ejecutables. Las alternativas indicadas con OR no se suman.
- [MPL 2.0](docs/third-party/MPL-2.0.txt). Mantener disponibles las fuentes de los archivos cubiertos y comunicar cómo obtenerlas. H2 permite optar por MPL 2.0 o EPL 1.0.
- Los componentes que incorporan otras obras, entre ellos AspectJ Weaver, Byte Buddy, Jackson y Tomcat, incluyen textos adicionales. Conservarlos completos, incluidos los correspondientes a ASM y a las bibliotecas incorporadas.

## Diez componentes sin archivo interno de licencia identificado

- JSpecify (The JSpecify Authors), SnakeYAML (SnakeYAML y otros contribuyentes), HikariCP (Brett Wooldridge), JBoss Logging (Red Hat) e Hibernate Models (Red Hat y los autores de Hibernate) declaran Apache 2.0. El texto se incluye arriba.
- Logback Classic y Core, Copyright (C) 1999-2026, QOS.ch. All rights reserved. Distribución dual [EPL 2.0 o LGPL 2.1](https://logback.qos.ch/license.html). Para la vía EPL se facilita el texto y las fuentes de ambos módulos.
- istack Commons Runtime. [Atribuciones de Oracle y condiciones EDL 1.0](docs/third-party/EDL-istack.txt), con avisos de las cabeceras de la versión 4.1.2 y condiciones de tres cláusulas de la distribución Eclipse.
- ANTLR 4 Runtime. Copyright (c) 2012-2017 The ANTLR Project. All rights reserved. Véase también el [texto BSD de la distribución 4.13.2](docs/third-party/BSD-ANTLR.txt).
- H2 Database Engine. Copyright 2004-2025 H2 Group. Initial Developer: H2 Group. [Licencia dual](https://www.h2database.com/html/license.html). Para la vía MPL se facilita el texto y las fuentes en esta revisión.

## Bibliotecas del archivo histórico

| Artefacto y versión · POM | Licencia declarada | Aviso interno | Fuentes |
| --- | --- | --- | --- |
| [HikariCP-7.0.2](https://repo.maven.apache.org/maven2/com/zaxxer/HikariCP/7.0.2/HikariCP-7.0.2.pom) | Apache-2.0 | No | [Código](https://repo.maven.apache.org/maven2/com/zaxxer/HikariCP/7.0.2/HikariCP-7.0.2-sources.jar) |
| [angus-activation-2.0.3](https://repo.maven.apache.org/maven2/org/eclipse/angus/angus-activation/2.0.3/angus-activation-2.0.3.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/org/eclipse/angus/angus-activation/2.0.3/angus-activation-2.0.3-sources.jar) |
| [antlr4-runtime-4.13.2](https://repo.maven.apache.org/maven2/org/antlr/antlr4-runtime/4.13.2/antlr4-runtime-4.13.2.pom) | BSD-3-Clause | No | [Código](https://repo.maven.apache.org/maven2/org/antlr/antlr4-runtime/4.13.2/antlr4-runtime-4.13.2-sources.jar) |
| [aspectjweaver-1.9.25.1](https://repo.maven.apache.org/maven2/org/aspectj/aspectjweaver/1.9.25.1/aspectjweaver-1.9.25.1.pom) | EPL-2.0 AND BSD-3-Clause AND Apache-1.1 | Sí | [Código](https://repo.maven.apache.org/maven2/org/aspectj/aspectjweaver/1.9.25.1/aspectjweaver-1.9.25.1-sources.jar) |
| [byte-buddy-1.17.8](https://repo.maven.apache.org/maven2/net/bytebuddy/byte-buddy/1.17.8/byte-buddy-1.17.8.pom) | Apache-2.0 | Sí | — |
| [classmate-1.7.3](https://repo.maven.apache.org/maven2/com/fasterxml/classmate/1.7.3/classmate-1.7.3.pom) | Apache-2.0 | Sí | — |
| [commons-logging-1.3.6](https://repo.maven.apache.org/maven2/commons-logging/commons-logging/1.3.6/commons-logging-1.3.6.pom) | Apache-2.0 | Sí | — |
| [h2-2.4.240](https://repo.maven.apache.org/maven2/com/h2database/h2/2.4.240/h2-2.4.240.pom) | MPL-2.0 OR EPL-1.0 | No | [Código](https://repo.maven.apache.org/maven2/com/h2database/h2/2.4.240/h2-2.4.240-sources.jar) |
| [hibernate-core-7.2.12.Final](https://repo.maven.apache.org/maven2/org/hibernate/orm/hibernate-core/7.2.12.Final/hibernate-core-7.2.12.Final.pom) | Apache-2.0 | Sí | — |
| [hibernate-models-1.0.1](https://repo.maven.apache.org/maven2/org/hibernate/models/hibernate-models/1.0.1/hibernate-models-1.0.1.pom) | Apache-2.0 | No | [Código](https://repo.maven.apache.org/maven2/org/hibernate/models/hibernate-models/1.0.1/hibernate-models-1.0.1-sources.jar) |
| [istack-commons-runtime-4.1.2](https://repo.maven.apache.org/maven2/com/sun/istack/istack-commons-runtime/4.1.2/istack-commons-runtime-4.1.2.pom) | EDL-1.0 | No | [Código](https://repo.maven.apache.org/maven2/com/sun/istack/istack-commons-runtime/4.1.2/istack-commons-runtime-4.1.2-sources.jar) |
| [jackson-annotations-2.21](https://repo.maven.apache.org/maven2/com/fasterxml/jackson/core/jackson-annotations/2.21/jackson-annotations-2.21.pom) | Apache-2.0 | Sí | — |
| [jackson-core-3.1.2](https://repo.maven.apache.org/maven2/tools/jackson/core/jackson-core/3.1.2/jackson-core-3.1.2.pom) | Apache-2.0 | Sí | — |
| [jackson-databind-3.1.2](https://repo.maven.apache.org/maven2/tools/jackson/core/jackson-databind/3.1.2/jackson-databind-3.1.2.pom) | Apache-2.0 | Sí | — |
| [jakarta.activation-api-2.1.4](https://repo.maven.apache.org/maven2/jakarta/activation/jakarta.activation-api/2.1.4/jakarta.activation-api-2.1.4.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/activation/jakarta.activation-api/2.1.4/jakarta.activation-api-2.1.4-sources.jar) |
| [jakarta.annotation-api-3.0.0](https://repo.maven.apache.org/maven2/jakarta/annotation/jakarta.annotation-api/3.0.0/jakarta.annotation-api-3.0.0.pom) | EPL-2.0 OR GPL-2.0 con Classpath Exception | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/annotation/jakarta.annotation-api/3.0.0/jakarta.annotation-api-3.0.0-sources.jar) |
| [jakarta.inject-api-2.0.1](https://repo.maven.apache.org/maven2/jakarta/inject/jakarta.inject-api/2.0.1/jakarta.inject-api-2.0.1.pom) | Apache-2.0 | Sí | — |
| [jakarta.persistence-api-3.2.0](https://repo.maven.apache.org/maven2/jakarta/persistence/jakarta.persistence-api/3.2.0/jakarta.persistence-api-3.2.0.pom) | EPL-2.0 OR EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/persistence/jakarta.persistence-api/3.2.0/jakarta.persistence-api-3.2.0-sources.jar) |
| [jakarta.servlet-api-6.1.0](https://repo.maven.apache.org/maven2/jakarta/servlet/jakarta.servlet-api/6.1.0/jakarta.servlet-api-6.1.0.pom) | EPL-2.0 OR GPL-2.0 con Classpath Exception | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/servlet/jakarta.servlet-api/6.1.0/jakarta.servlet-api-6.1.0-sources.jar) |
| [jakarta.transaction-api-2.0.1](https://repo.maven.apache.org/maven2/jakarta/transaction/jakarta.transaction-api/2.0.1/jakarta.transaction-api-2.0.1.pom) | EPL-2.0 OR GPL-2.0 con Classpath Exception | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/transaction/jakarta.transaction-api/2.0.1/jakarta.transaction-api-2.0.1-sources.jar) |
| [jakarta.xml.bind-api-4.0.4](https://repo.maven.apache.org/maven2/jakarta/xml/bind/jakarta.xml.bind-api/4.0.4/jakarta.xml.bind-api-4.0.4.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/jakarta/xml/bind/jakarta.xml.bind-api/4.0.4/jakarta.xml.bind-api-4.0.4-sources.jar) |
| [jaxb-core-4.0.6](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/jaxb-core/4.0.6/jaxb-core-4.0.6.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/jaxb-core/4.0.6/jaxb-core-4.0.6-sources.jar) |
| [jaxb-runtime-4.0.6](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/jaxb-runtime/4.0.6/jaxb-runtime-4.0.6.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/jaxb-runtime/4.0.6/jaxb-runtime-4.0.6-sources.jar) |
| [jboss-logging-3.6.3.Final](https://repo.maven.apache.org/maven2/org/jboss/logging/jboss-logging/3.6.3.Final/jboss-logging-3.6.3.Final.pom) | Apache-2.0 | No | [Código](https://repo.maven.apache.org/maven2/org/jboss/logging/jboss-logging/3.6.3.Final/jboss-logging-3.6.3.Final-sources.jar) |
| [jspecify-1.0.0](https://repo.maven.apache.org/maven2/org/jspecify/jspecify/1.0.0/jspecify-1.0.0.pom) | Apache-2.0 | No | [Código](https://repo.maven.apache.org/maven2/org/jspecify/jspecify/1.0.0/jspecify-1.0.0-sources.jar) |
| [jul-to-slf4j-2.0.17](https://repo.maven.apache.org/maven2/org/slf4j/jul-to-slf4j/2.0.17/jul-to-slf4j-2.0.17.pom) | MIT | Sí | — |
| [log4j-api-2.25.4](https://repo.maven.apache.org/maven2/org/apache/logging/log4j/log4j-api/2.25.4/log4j-api-2.25.4.pom) | Apache-2.0 | Sí | — |
| [log4j-to-slf4j-2.25.4](https://repo.maven.apache.org/maven2/org/apache/logging/log4j/log4j-to-slf4j/2.25.4/log4j-to-slf4j-2.25.4.pom) | Apache-2.0 | Sí | — |
| [logback-classic-1.5.32](https://repo.maven.apache.org/maven2/ch/qos/logback/logback-classic/1.5.32/logback-classic-1.5.32.pom) | EPL-2.0 OR LGPL-2.1 | No | [Código](https://repo.maven.apache.org/maven2/ch/qos/logback/logback-classic/1.5.32/logback-classic-1.5.32-sources.jar) |
| [logback-core-1.5.32](https://repo.maven.apache.org/maven2/ch/qos/logback/logback-core/1.5.32/logback-core-1.5.32.pom) | EPL-2.0 OR LGPL-2.1 | No | [Código](https://repo.maven.apache.org/maven2/ch/qos/logback/logback-core/1.5.32/logback-core-1.5.32-sources.jar) |
| [micrometer-commons-1.16.5](https://repo.maven.apache.org/maven2/io/micrometer/micrometer-commons/1.16.5/micrometer-commons-1.16.5.pom) | Apache-2.0 | Sí | — |
| [micrometer-observation-1.16.5](https://repo.maven.apache.org/maven2/io/micrometer/micrometer-observation/1.16.5/micrometer-observation-1.16.5.pom) | Apache-2.0 | Sí | — |
| [slf4j-api-2.0.17](https://repo.maven.apache.org/maven2/org/slf4j/slf4j-api/2.0.17/slf4j-api-2.0.17.pom) | MIT | Sí | — |
| [snakeyaml-2.5](https://repo.maven.apache.org/maven2/org/yaml/snakeyaml/2.5/snakeyaml-2.5.pom) | Apache-2.0 | No | [Código](https://repo.maven.apache.org/maven2/org/yaml/snakeyaml/2.5/snakeyaml-2.5-sources.jar) |
| [spring-aop-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-aop/7.0.7/spring-aop-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-aspects-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-aspects/7.0.7/spring-aspects-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-beans-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-beans/7.0.7/spring-beans-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-boot-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot/4.0.6/spring-boot-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-autoconfigure-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-autoconfigure/4.0.6/spring-boot-autoconfigure-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-data-commons-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-data-commons/4.0.6/spring-boot-data-commons-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-data-jpa-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-data-jpa/4.0.6/spring-boot-data-jpa-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-h2console-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-h2console/4.0.6/spring-boot-h2console-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-hibernate-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-hibernate/4.0.6/spring-boot-hibernate-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-http-converter-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-http-converter/4.0.6/spring-boot-http-converter-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-jackson-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-jackson/4.0.6/spring-boot-jackson-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-jarmode-tools-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-jarmode-tools/4.0.6/spring-boot-jarmode-tools-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-jdbc-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-jdbc/4.0.6/spring-boot-jdbc-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-jpa-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-jpa/4.0.6/spring-boot-jpa-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-persistence-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-persistence/4.0.6/spring-boot-persistence-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-servlet-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-servlet/4.0.6/spring-boot-servlet-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-sql-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-sql/4.0.6/spring-boot-sql-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-tomcat-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-tomcat/4.0.6/spring-boot-tomcat-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-transaction-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-transaction/4.0.6/spring-boot-transaction-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-web-server-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-web-server/4.0.6/spring-boot-web-server-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-boot-webmvc-4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-webmvc/4.0.6/spring-boot-webmvc-4.0.6.pom) | Apache-2.0 | Sí | — |
| [spring-context-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-context/7.0.7/spring-context-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-core-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-core/7.0.7/spring-core-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-data-commons-4.0.5](https://repo.maven.apache.org/maven2/org/springframework/data/spring-data-commons/4.0.5/spring-data-commons-4.0.5.pom) | Apache-2.0 | Sí | — |
| [spring-data-jpa-4.0.5](https://repo.maven.apache.org/maven2/org/springframework/data/spring-data-jpa/4.0.5/spring-data-jpa-4.0.5.pom) | Apache-2.0 | Sí | — |
| [spring-expression-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-expression/7.0.7/spring-expression-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-jdbc-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-jdbc/7.0.7/spring-jdbc-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-orm-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-orm/7.0.7/spring-orm-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-tx-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-tx/7.0.7/spring-tx-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-web-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-web/7.0.7/spring-web-7.0.7.pom) | Apache-2.0 | Sí | — |
| [spring-webmvc-7.0.7](https://repo.maven.apache.org/maven2/org/springframework/spring-webmvc/7.0.7/spring-webmvc-7.0.7.pom) | Apache-2.0 | Sí | — |
| [tomcat-embed-core-11.0.21](https://repo.maven.apache.org/maven2/org/apache/tomcat/embed/tomcat-embed-core/11.0.21/tomcat-embed-core-11.0.21.pom) | Apache-2.0 | Sí | — |
| [tomcat-embed-el-11.0.21](https://repo.maven.apache.org/maven2/org/apache/tomcat/embed/tomcat-embed-el/11.0.21/tomcat-embed-el-11.0.21.pom) | Apache-2.0 | Sí | — |
| [tomcat-embed-websocket-11.0.21](https://repo.maven.apache.org/maven2/org/apache/tomcat/embed/tomcat-embed-websocket/11.0.21/tomcat-embed-websocket-11.0.21.pom) | Apache-2.0 | Sí | — |
| [txw2-4.0.6](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/txw2/4.0.6/txw2-4.0.6.pom) | EDL-1.0 | Sí | [Código](https://repo.maven.apache.org/maven2/org/glassfish/jaxb/txw2/4.0.6/txw2-4.0.6-sources.jar) |

## Otros materiales conservados

Los scripts de Maven Wrapper mantienen sus cabeceras Apache 2.0. JavaDoc conserva sus propios [textos legales](docs/apidocs/legal), incluidos los de jQuery, jQuery UI y DejaVu. Al redistribuir esa documentación, mantener juntos los recursos y sus correspondientes avisos.
