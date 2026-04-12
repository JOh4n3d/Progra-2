#nota mental: ¿Que es append?
class Carrito:
    def __init__(self):
        self.codigo = 0
        self.nroProduc = 0
        self.nomProd = []
        self.cantidad = []
        self.precio = []

    def leer(self):
        self.codigo = int(input("Codigo: "))
        self.nroProduc = int(input("Nro de Productos: "))
        
        for i in range(self.nroProduc):
            self.nomProd.append(input("Nombre del producto: "))
            self.cantidad.append(int(input("Cantidad del producto: ")) )
            self.precio.append(float(input("Precio: ")))

    def mostrar(self):
        print(f"Codigo: {self.codigo}")
        print(f"Nro de Productos: {self.nroProduc}")
        for i in range(self.nroProduc):
            print(f"Producto: {self.nomProd[i]} ; Cantidad: {self.cantidad[i]} ; Precio: {self.precio[i]}")

    def mostrarPrecio(self, x):
        encontrado = False
        for i in range(self.nroProduc):
            if self.precio[i] == x:
                print(f"El producto: {self.nomProd[i]} tiene un precio de Bs {self.precio[i]}")
                encontrado = True
                break

    def verificarX(self, x):
        if x in self.nomProd:
            print("Existe")
        else:
            print("No existe")

    def mayorPrecio(self):
        if self.nroProduc == 0:
            print("El carrito está vacío.")
            return
        
        max_precio = max(self.precio)
        indice = self.precio.index(max_precio)
        print(f"El producto más caro es: {self.nomProd[indice]} con un precio de Bs {max_precio}")

    def costoTotal(self):
        tot = 0
        for i in range(self.nroProduc):
            tot += self.cantidad[i] * self.precio[i]
        print(f"El costo es: Bs. {tot}")


class Sector:
    def __init__(self):
        self.nombre = ""
        self.nroProduc = 0
        self.nomProd = []
        self.precio = []

    def leer(self):
        self.nombre = input("Nombre del sector: ")
        self.nroProduc = int(input("Numero de productos: "))
        for i in range(self.nroProduc):
            self.nomProd.append(input("Nombre del producto: "))
            self.precio.append(float(input("Precio: ")))

    def mostrar(self):
        print("-" * 38)
        print(f"Sector: {self.nombre}")
        print(f"Nro de productos: {self.nroProduc}")
        print("-" * 38)
        for i in range(self.nroProduc):
            print(f"Producto: {self.nomProd[i]} ; Precio: {self.precio[i]}")

if __name__ == "__main__":
    c1 = Carrito()
    print("-" * 50)
    c1.leer()
    c1.mostrar()

    print("-" * 50)
    busqueda_precio = float(input("Que productos con precio x desea saber?: "))
    c1.mostrarPrecio(busqueda_precio)

    print("-" * 50)
    pnom = input("Que producto desea buscar?: ")
    c1.verificarX(pnom)

    print("-" * 50)
    c1.mayorPrecio()

    print("-" * 50)
    c1.costoTotal()

    print("-" * 50)
    s1 = Sector()
    s1.leer()
    s1.mostrar()