<<<<<<< HEAD
## Requisitos Previos

- Docker y Docker Compose instalados.
- Puertos Disponibles:
	8080 → ms-identity

	8081 → ms-account

	5433 → DB Identity

	5434 → DB Account

	9092 y 2181 → Kafka/Zookeeper

##Paso a Paso

### Levantar arquitectura desde la ruta C:\Users\57314\OneDrive\Documents\NetBeansProjects\Devsu\compose contruyendo imágenes y levantando las bases de datos y microservicios

docker compose up --build -d

### Verificar estados de los ms por su respectivo puerto garantizando que respondan con {"status":"UP"}

curl http://localhost:8080/actuator/health
curl http://localhost:8081/actuator/health


## Endpoints 

### Ms-identity 
POST	/api/clientes					Crea un nuevo cliente
GET	/api/clientes/{clienteId}			Obtiene datos del cliente
PUT	`/api/clientes/{clienteId}/estado?estado=true	Cambia estado cliente
DELETE	/api/clientes/{clienteId}			Elimina cliente

## Endpoints 
### Ms-account
POST	/api/cuentas				    			Crea cuenta bancaria
GET	/api/cuentas/{numero}		   	    			Obtiene una cuenta
PUT	`/api/cuentas/{numero}/estado?estado=true   			Cambia estado de cuenta
POST	/api/movimientos			    			Registra depósito o retiro
GET	/api/movimientos/{numeroCuenta}	    		    		Lista movimientos de una cuenta
GET	/api/reportes?cliente=C014&desde=2025-10-01&hasta=2025-10-10	Genera reporte por cliente y rango de fechas


## Tests

 ### Prueba unitaria ms-identity en la ruta: src/test/java/com/devsu/identity/domain/ClienteTest.java para verificar que el método desactivar cambie correctamente.

### Prueba de integración ms-account en la ruta src/test/java/com/devsu/account/integration/MovIntegrationCompleteFlowTest.java para simular el flujo completo:

	1. Creación de cuenta.

	2. Realizar depósito.

	3. Validación saldo final y movimiento registrado.

### Ejecución de Test
Comando: mvn clean test

### Resultado esperado: Tests run: 1, Failures: 0, Errors: 0


## Collection para Postman

### MS identity API

- Crear Cliente
- Consultar Cliente
- Actualizar Estado Cliente
- Eliminar Cliente

### MS Account API
		
#### Cuentas
- Crear Cuenta
- Obtener cuenta por número
- Cambiar estado de cuenta

#### Movimientos
- Registrar depósito
- Registrar retiro
- Listar Movimientos por cuenta
		
#### Reportes
- Consultar Estado de cuenta

---

## También se pueden realizar ejecuciones con Curl
 ### Ejemplo:

curl -X POST http://localhost:8080/api/clientes \
-H "Content-Type: application/json" \
-d '{
  "clienteId": "C014",
  "contrasena": "clave123",
  "persona": {
    "nombre": "Maria Arrieta",
    "genero": "Femenino",
    "edad": 28,
    "identificacion": "7218323",
    "direccion": "Av. Central 45-20",
    "telefono": "321-643-6543"
  }
}'


## URLS base tanto local como dentro de Docker Compose

http://localhost:8080
http://localhost:8081

**Importante**
Internamente, los contenedores se comunican usando sus respectivos nombres (ms-identity, account-db, kafka), pero externamente el host expone 	localhost:puerto.


## Comandos adicionales útiles para Docker Compose
   ### Detener contenedores
          docker compose down

   ### Eliminar volúmenes y redes
	  docker compose down -v

## Resutado final

- Ambos MS responden con {"status":"UP"}
- Los endpoints funcionan correctamente tanto en postman como desde comandos curl
- Kafka intercambia eventos entre microservicios correctamente
- Las pruebas unitarias e integraciones pasan exitosamente.
- Todo el ecosistema se ejecuta de forma autónoma con un único comando:
 
	docker compose up --build -d
=======
# Devsu-Microservicios
Proyecto de microservicios con Docker, Kafka y PostgreSQL.
>>>>>>> 33e0b046cb6c7408fcf32cc55c300517389ccdae
