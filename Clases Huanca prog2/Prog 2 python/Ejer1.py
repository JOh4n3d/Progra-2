n = int(input("Ingrese el numero de edades: "))
s=0
for i in range(1, n+1):
    e = int(input("Ingrese la edad: "))
    s = s+e
print("Promedio: ",s/n)
