# Ajinomen Mod (Forge 1.20.1)

Mod de fans: sopas instantaneas Ajinomen en Minecraft.

## Compilar

Requisitos: JDK 17.

Opcion A (recomendada, 100% segura):
1. Descarga el MDK de Forge 1.20.1 (47.x) desde https://files.minecraftforge.net
2. Descomprimelo y copia dentro SOLO la carpeta `src/` de este proyecto (reemplaza la que trae el MDK).
3. Borra `src/main/java/com/example` del MDK si queda algo.
4. Ejecuta `gradlew build` (o `gradlew runClient` para probarlo).

Opcion B: usa este proyecto tal cual con Gradle 8.1.1+ instalado:
`gradle wrapper --gradle-version 8.1.1` y luego `gradlew build`.

El .jar queda en `build/libs/ajinomen-1.0.0.jar` -> copialo a la carpeta `mods` de Forge 1.20.1.

## Recetas (todas sin forma, en mesa de crafteo)

| Item | Receta |
|------|--------|
| Harina de trigo x2 | 3 trigo |
| Fideos crudos x2 | 2 harina + 1 huevo |
| Bloque de fideos fritos | Fideos crudos en horno / ahumador / fogata |
| Sazonador base x2 | azucar + harina de hueso |
| Sobre Pollo x2 | sazonador + pollo cocido |
| Sobre Carne x2 | sazonador + carne cocida |
| Sobre Oriental x2 | sazonador + alga seca + hongo marron |
| Sobre Picante x2 | sazonador + tinte rojo + polvo de blaze |
| Sobre Camaron x2 | sazonador + bacalao cocido |
| Ajinomen (cualquier sabor) | bloque de fideos fritos + sobre del sabor + bol |
| Super Ajinomen | los 5 ajinomen + manzana dorada |

## Efectos

| Sopa | Efectos |
|------|---------|
| Pollo | Regeneracion II (10s), Absorcion I (60s) |
| Carne | Fuerza I (90s), Resistencia I (60s) |
| Oriental | Velocidad II (90s), Prisa I (90s) |
| Picante | Fuerza II (45s), Resistencia al fuego (120s) |
| Camaron | Respiracion acuatica (3m), Gracia del delfin (2m), Vision nocturna (2m) |
| Super Ajinomen | Fuerza II, Velocidad II, Prisa, Resistencia, Salto II, Regeneracion II, Absorcion II, Vision nocturna (hasta 3m) |

Al comerlas devuelven el bol.

## Compilar SIN instalar nada (GitHub Actions)

1. Crea un repositorio en github.com y sube todo el contenido de esta carpeta (incluida `.github`).
2. Ve a la pestaña **Actions** -> "Compilar mod" -> espera ~5 minutos.
3. Entra a la ejecucion terminada, baja **ajinomen-mod** (Artifacts) y dentro esta el `.jar`.
4. Pon el `.jar` en `.minecraft/mods` (Forge 1.20.1 instalado). Tus amigos tambien lo necesitan.
