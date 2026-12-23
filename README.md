# PhegazoNPC API

API Java para que otros plugins Bukkit/Spigot integren NPCs de PhegazoNPC. Este repositorio contiene los contratos públicos (interfaz, modelo, eventos y enums); no incluye la implementación que crea ni administra NPCs.

## Requisitos

- Java 8 o superior.
- Gradle 8.12 para compilar desde el código fuente.
- Bukkit/Spigot API 1.8.8 o compatible. El servidor y el plugin proveedor deben estar instalados para usar la API en ejecución.

## Importar con JitPack

En el proyecto consumidor, configura JitPack como repositorio Maven si aún no está configurado:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}
```

Agrega esta única dependencia en `dependencies` (cambia la versión por el tag que quieras usar):

```groovy
compileOnly 'com.github.velezito-prog:phegazonpc-api:v1.0.0'
```

La dependencia es `compileOnly` porque la implementación debe proveerla el plugin PhegazoNPC en el servidor; no empaquetes otra copia de la API dentro de tu plugin. El plugin consumidor también debe declarar PhegazoNPC como dependencia en su `plugin.yml`.

## Qué expone

- `PhegazoNPCAPI`: consulta NPCs por ID o grupo, comprueba entidades, crea, elimina y teletransporta NPCs, y registra listeners de click.
- `NpcInfo`: datos de un NPC, como nombre, tipo de entidad, mundo, posición, orientación y grupo.
- `NpcSpawnEvent`, `NpcDestroyEvent` y `NpcClickEvent`: eventos Bukkit; el evento de click es cancelable.
- Enums de configuración: `ActionType`, `ClickType`, `GlowColor`, `NametagMode` y `PoseType`.

Este artefacto solo define los tipos de la API. La forma de obtener una instancia de `PhegazoNPCAPI` depende de cómo la implemente y exponga el plugin proveedor.

## Compilar

```sh
gradle clean build
```

El JAR se genera en `build/libs/`. La API de Spigot se usa solo para compilar y no se incluye en el JAR.

## Publicar una versión

Cada `push` ejecuta automáticamente el workflow **Compilar**, que valida el proyecto con `gradle clean build`. Al hacer `push` a la rama predeterminada, el mismo workflow también crea una GitHub pre-release con el JAR compilado y el tag automático `v0.0.0-build.<número-de-ejecución>`. Si se vuelve a ejecutar el mismo workflow, no duplica una release ya creada. En las demás ramas solo compila.

Para publicar una versión estable con un número elegido, en la pestaña **Actions** ejecuta **Publicar versión** e ingresa la versión sin prefijo `v`, por ejemplo `1.0.0`. Ese workflow crea el tag `v1.0.0` y una GitHub Release adjuntando el JAR generado en `build/libs/`. JitPack también puede construir esas versiones con la dependencia indicada arriba.