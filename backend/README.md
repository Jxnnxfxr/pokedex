# Pokedex Backend (fake / documentable)

Este backend está pensado para **documentar** la arquitectura y el CRUD del proyecto:
- Spring Boot (Java)
- API REST
- MongoDB Atlas (DB `PokemonDB`, colección `Pokemons`)

Aunque en el aula no se pueda ejecutar por restricciones del entorno, el código está
organizado como un backend real (Controller -> Service -> Repository).

## Ejecutar (si el entorno lo permite)
```bash
mvn spring-boot:run
```

## Endpoints (CRUD)
- GET    /api/pokemons
- GET    /api/pokemons/{id}
- POST   /api/pokemons
- PUT    /api/pokemons/{id}
- DELETE /api/pokemons/{id}

## Perfiles
- `mongo` (por defecto): intenta conectar con MongoDB (Atlas o local)
- `mock`: usa almacenamiento en memoria para poder “simular” el CRUD sin Mongo

Ejemplo:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mock
```
