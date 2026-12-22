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
| GET | `/api/v1/museums?country=ESP` | Obtiene todos los museos por país. El filtro es opcional (si no se pone, se obtienen todos). | 200 (también si la lista está vacía), 400 si el país no se puede convertir |
| GET | `/api/v1/museums/{id}` | Obtiene el detalle de un museo. | 200 o 404 |
| GET | `/api/v1/museums/{id}/art-pieces` | Obtiene todas las obras de un museo. | 200 (devuelve `[]` si no hay obras) |
| POST | `/api/v1/museums` | Crea un nuevo museo y devuelve su URI en `Location`. | 201, 400 si el cuerpo no es válido, 415 si el tipo de contenido no es compatible |
| PUT | `/api/v1/museums/{id}` | Sustituye los datos de un museo existente. | 200, 404 si no existe, 400 si el cuerpo no es válido, 415 si el tipo de contenido no es compatible |
| DELETE | `/api/v1/museums/{id}` | Elimina un museo. | 204 si se elimina correctamente, 404 si no existe, 500 si tiene obras asociadas |
| GET | `/api/v1/art-pieces?period=BAROQUE&type=SCULPTURE&year=1763` | Obtiene todas las obras filtradas por época artística y/o tipo de obra y/o año. Los filtros son opcionales (si no se pone ninguno, se obtienen todas las obras). | 200 si se encuentra o si está la lista vacía ([]), 400 si algún parámetro no está bien puesto |
| GET | `/api/v1/art-pieces/{id}` | Obtiene el detalle de una obra. | 200 o 404 |
| POST | `/api/v1/art-pieces` | Crea una nueva obra y devuelve su URI en `Location`. | 201, 400 si el cuerpo no es válido, 404 si el museo indicado no existe, 415 si el tipo de contenido no es compatible |
| PUT | `/api/v1/art-pieces/{id}` | Sustituye los datos de una obra existente. | 200, 404 si no existe, 400 si el cuerpo no es válido, 415 si el tipo de contenido no es compatible |
| PATCH | `/api/v1/art-pieces/{id}` | Modifica determinadas propiedades de una obra. | 200, 404 si la obra no existe, 400 si el cuerpo no es válido, 415 si el tipo de contenido no es compatible |
| DELETE | `/api/v1/art-pieces/{id}` | Elimina una obra de arte. | 204 si se elimina correctamente, 404 si no existe |

## Reglas de negocio
- Cada obra pertenece a un museo mediante `museumId`. Al crear una obra, el museo indicado debe existir.
- No se puede eliminar un museo mientras tenga obras asociadas.
- Las consultas de detalle y las operaciones PUT, PATCH y DELETE por ID requieren que el recurso exista; si no, se responde con `404`.
- El país del museo, el periodo artístico y el tipo de obra están limitados a los valores definidos por `Country`, `ArtPeriod` y `PieceType`.


## Ampliaciones
- PATCH que cambia un campo (`PATCH /api/v1/art-pieces/{id}`).
- Filtros combinados en `GET /api/v1/art-pieces` con tres parámetros (época artística, tipo de obra y año de publicación).
- PUT del recurso secundario (`PUT /api/v1/art-pieces/{id}`).
- Filtrado de los museos por país.

## Decisiones
El año de la obra que sea antes de Cristo (a. C.) está representado en números negativos. Por ejemplo, el año 100 a. C. se representa como `-100`.
