# Ejercicio 5 — Monitor de intentos de acceso

**Tema:** Métodos

## Objetivo

Simular un sistema backend que controla los intentos de inicio de sesión de un usuario.

## Instrucciones

1. Solicita mediante `Scanner` un nombre de usuario y una contraseña.
2. Crea un método `validarCredenciales()` que determine si los datos son correctos.
3. Permite al usuario realizar hasta 3 intentos para ingresar correctamente.
4. Utiliza un ciclo `while` para controlar los intentos.
5. Si las credenciales son correctas, muestra un mensaje de acceso permitido y finaliza el proceso.
6. Si supera los 3 intentos, muestra un mensaje indicando que la cuenta ha sido bloqueada.
