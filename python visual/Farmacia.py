class Farmacia:
    def __init__(self):
        print("ingrese nombre de la Farmacia")
        self.nombre=input
        print("Ingrese la cantidad de medicamentos")
        self.nMed=int(input)
        self.medicamentos=[]
      # self.medicamentos=[[100]for _ in range(2)] #comprension de listas           alt+z para mostrar el codigo para pantallas pequeñas
        for i in range(self.nMed):
            med=[]
            print ("Ingrese nombre:")
            med.append(input())
            print("Ingrese cantidad")
            med.append(int(input()))
            self.medicamentos.append(med)

    def __sub__(self, x):
        sw=False
        for i in range(0,self.nMed):
            if x == self.medicamentos[0][i]:
                sw=True

        if sw:print(f"Si hay un medicamento con nombre {x}")
        else:print(f"No hay un medicamento con nombre {x}")

    def __mul__(self,y):
        for k in range(self.nMed):
            if self.medicamentos[k][1]<10:
                self.medicamentos[k][1]+=y

    def mostrar(self):
        print("farmacia",self.nombre)
        print("nroMed",self.nMed)
        for v in self.medicamentos:
            print(v)