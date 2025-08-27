import math

# Función para calcular el promedio
def promedio(valores):
    return sum(valores) / len(valores)

# Función para calcular la desviación estándar
def desviacion(valores):
    prom = promedio(valores)
    suma = sum((x - prom) ** 2 for x in valores)
    return math.sqrt(suma / (len(valores) - 1))

# Programa principal
numeros = list(map(float, input("Ingrese 10 números separados por espacio: ").split()))

print(f"El promedio es {promedio(numeros):.2f}")
print(f"La desviación estándar es {desviacion(numeros):.5f}")
