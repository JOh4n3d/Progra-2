class Herramienta():
    #atributos
    nombre=None
    material=None
    cantidad=None
    #metodos
    def leer(self):
        print("Ingrese la Herramienta: ")
        self.nombre=input()
        self.material=input()
        self.cantidad=int(input())
    def mostrar(self):
        print("Herramienta: ")
        print(self.nombre,self.material,self.cantidad)

class Calzado():
    #atributos
    marca=None
    material=None
    numero=None
    tipo=None
    color=None
    #metodos
    def leer(self):
        print("Ingrese el Calzado: ")
        self.marca=input()
        self.material=input()
        self.numero=int(input())
        self.tipo=input()
        self.color=input()
    def mostrar(self):
        print("Calzado: ")
        print(self.marca , self.material , self.numero, self.tipo , self.color)

h1 = Herramienta()
h1.leer()
h1.mostrar()

c1 = Calzado()
c1.leer()
c1.mostrar()