<?php
include 'db.php';

?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Examen</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <link href="index.css" rel="stylesheet">
</head>
<body>


    <h2>Laboratorio</h2>
        <p>CREA UN NUEVO LABORATORIO
            <a href="crear.php" class="btn btn-primary">CREAR</a>
        </p>
    <table border = "1" class="table table-sm">
        <thead>
            <tr>
                <th >ID</th>
                <th>PISO</th>
                <th>CANTIDAD DE EQUIPOS</th>
                <th>DENOMINATIVO</th>
                <th>Acciones</th>
            </tr>   
        </thead>
        <tbody>
            <?php
            $resultado = $conn->query("SELECT * FROM laboratorio");
            while($fila = $resultado->fetch_assoc()) { ?>
            <tr>
                <td><?php echo $fila['idAula']; ?></td>
                <td><?php echo $fila['piso']; ?></td>
                <td><?php echo $fila['cantidad_equipos']; ?></td>
                <td><?php echo $fila['denominativo']; ?></td>
                <td>
                    <a href="editar.php?idEditar=<?php echo $fila['idAula']; ?> " class="btn btn-primary">Editar</a>
                    <a href="eliminar.php?idEliminar=<?php echo $fila['idAula']; ?> " class="btn btn-danger">Eliminar</a>
                </td>
            </tr>
            <?php } ?>

            
        </tbody>
    </table>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>    
</body>
</html>