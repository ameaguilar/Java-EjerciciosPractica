# Ejercicio 3 — ATM básico

**Tema:** Control de flujo

## Objetivo

Crear un programa que simule una interfaz básica de cajero automático (ATM). El programa recibe una opción que indica la operación que el usuario desea realizar y muestra un mensaje correspondiente en consola.

## Operaciones disponibles

1. Retirar dinero
2. Transferencia
3. Depósito
4. Pago de servicios

## Instrucciones

1. Define un método `operacionATM(opcion)` que reciba como parámetro un número del 1 al 4.
2. Utiliza una estructura de control (`switch` o `if-else`) para determinar qué mensaje mostrar según la opción ingresada.
3. Imprime en consola el mensaje que indica la operación seleccionada.
4. Si el número no corresponde a ninguna opción, muestra: **“Opción no válida. Por favor selecciona una opción entre 1 y 4.”**
