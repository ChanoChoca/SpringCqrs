# Patrón CQRS

En este ejemplo he adjuntado código de como sería implementar CQRS físico simple.

Es un patrón que se recomienda aplicar en microservicios, y se aplica cuando ocurre algunos de los siguientes inconvenientes:

- Hay mucha lectura a comparación de escritura o viceversa, lo cual requerís escalar de forma personalizada.
- La lectura es lenta y se puede usar mejor otra estrategia (como cambiar de base de datos), o la escritura es lenta y la idea es la misma.

**Se tienen dos elementos comunes:**

- Command: encargado de las operaciones create/update/delete, sin devolver respuesta y utilizando un POJO para introducir los datos necesarios.
- Query: encargado de la operaciones find, donde se debe retornar DTOs.

Se tienen 4 casos base de implementación de CQRS:

## Monolito + DB única (CQRS lógico)

![imagen](/images/1.png)

- Se usan los mismos modelos de persistencia tanto para lectura como para escritura.
- Se ejecutan transacciones de forma directa sobre la base de datos.
- Se aplican operaciones de lectura inmediatamente después de la escritura dentro de la misma transacción.

## Monolito + DB master/replica (CQRS físico)

![imagen](/images/2.png)

- Se separa la lectura de la escritura usando replicas de la base de datos para consultas.
- Se actualizan los datos de lectura a partir de los cambios del master, con posible retraso.
- Se mantiene la infraestructura cercana al monolito, sin servicios adicionales.

## Microservicio único con write/read separados

![imagen](/images/3.png)

- Se crean servicios distintos para operaciones de escritura y lectura.
- Se construyen proyecciones explícitas para consultas a partir de los datos escritos.
- Se replican los cambios de escritura hacia los modelos de lectura de manera controlada, aceptando consistencia eventual.

## Microservicio desacoplado con CRC

![imagen](/images/4.png)

- Se capturan los cambios en la base de datos mediante un bus de eventos (CDC).
- Se transforman y envían esos eventos a servicios de lectura usando mensajería (Kafka, RabbitMQ, etc).
- Se integran tecnologías distintas para lectura y escritura, manteniendo máxima independencia entre componentes.

