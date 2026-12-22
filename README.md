# JoyfeMuseum
> Autor: Ángel Ballesteros Cano · 2.º DAW · DWES · Proyecto 1

## Tema
Representación de una colección de museos (recurso principal) con sus respectivos cuadros o esculturas (recurso secundario). Se relacionan a través del ID del recurso principal en el recurso secundario, es decir, el cuadro o la escultura contiene el ID del museo al que pertenece.

## Cómo arrancarla
```bash
./mvnw spring-boot:run
```
En PowerShell
```bash
./mvnw.cmd spring-boot:run
```
La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar.

## Endpoints
| Método | Ruta | Qué hace | Respuesta |
| :-: | -- | -- | -- |
| GET | `/api/v1/museums?country=ESP` | Obtiene todos los museos por país. El filtro es opcional (si no se pone, se obtienen todos). | 200 |
| GET | `/api/v1/museums/{id}` | Obtiene el detalle de un museo. | 200 o 404 |
| GET | `/api/v1/museums/{id}/art-pieces` | Obtiene todas las obras de un museo. | 200, 404 si no existe el museo |
| POST | `/api/v1/museums` | Crea un nuevo museo. | 204 |
| PUT | `/api/v1/museums/{id}` | Modifica un museo existente. |  |
| DELETE | `/api/v1/museums/{id}` | Elimina un museo. | 204 |
| GET | `/api/v1/art-pieces?period=BAROQUE&type=SCULPTURE&year=1763` | Obtiene todas las obras filtradas por época artística y/o tipo de obra y/o año. Los filtros son opcionales (si no se pone ninguno, se obtienen todas las obras). | 200 |
| GET | `/api/v1/art-pieces/{id}` | Obtiene el detalle de una obra. | 200 o 404 |
| POST | `/api/v1/art-pieces` | Crea una nueva obra. | 204 |
| PUT | `/api/v1/art-pieces/{id}` | Modifica una obra. |  |
| PATCH | `/api/v1/art-pieces/{id}` | Modifica determinadas propiedades de una obra. |  |
| DELETE | `/api/v1/art-pieces/{id}` | Elimina una obra de arte. | 204 |

## Reglas de negocio


## Ampliaciones
- PATCH que cambia un campo (`PATCH /api/v1/art-pieces/{id}`).
- Filtros combinados en `GET /api/v1/art-pieces` con tres parámetros (época artística, tipo de obra y año de publicación).
- PUT del recurso secundario (`PUT /api/v1/art-pieces/{id}`).
- Filtrado de los museos por país.

## Decisiones
El año de la obra que sea antes de Cristo (a. C.) está representado en números negativos. Por ejemplo, el año 100 a. C. se representa como `-100`.
