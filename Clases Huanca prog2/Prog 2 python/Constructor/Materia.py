class Materia():
    def __init__(self,s,d,ss):
        self.sigla=s
        self.descripcion=d
        self.semestre=ss
    def mostrar(self):
        print("Sigla: ",self.sigla, "| Descripcion: ",self.descripcion, "| Semestre: ",self.semestre)

#####
m = Materia("INF-121","Programacion II",2)
m.mostrar()
n = Materia("INF-131","Programacion III",3)
n.mostrar()