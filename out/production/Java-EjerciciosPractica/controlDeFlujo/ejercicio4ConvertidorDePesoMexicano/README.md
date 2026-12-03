# Ejercicio 4 — Convertidor de peso mexicano

**Tema:** Control de flujo

## Objetivo

Crear un programa que convierta una cantidad en pesos mexicanos a otra moneda extranjera. El programa recibe una cantidad y una opción que indica la divisa deseada.

## Opciones disponibles

1. Dólares estadounidenses (USD)
2. Euros (EUR)
3. Yenes japoneses (JPY)
4. Libras esterlinas (GBP)
5. Francos suizos (CHF)

## Instrucciones

1. Define un método `convertirDivisa(cantidad, opcion)` que reciba:
   - `cantidad`: monto en pesos mexicanos.
   - `opcion`: número de la divisa deseada, del 1 al 5.
2. Utiliza una estructura de control (`switch` o `if-else`) para realizar la conversión según la opción indicada.
3. Muestra el monto convertido y la moneda destino en consola. Ejemplo: `100 MXN son 4.05 GBP`.
4. Si la opción no corresponde a ninguna de las anteriores, muestra: **“Opción no válida. Por favor selecciona un número del 1 al 5.”**
