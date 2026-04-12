<?php
include 'db.php';

if(isset($_POST['crear'])){
    $idAula = $_POST['idAula'];
    $piso = $_POST['piso'];
    $cantidad_equipos = $_POST['cantidad_equipos'];
    $denominativo = $_POST['denominativo'];

    $sql = ("INSERT INTO laboratorio (idAula, piso, cantidad_equipos, denominativo) VALUES ('$idAula', '$piso', '$cantidad_equipos', '$denominativo')");

    $conn->query($sql);

    header("Location: index.php");
}
?>

<h2>Crear un nuevo laboratorioe</h2>
<form action="" method="POST">
    <label for="">ID: </label>
    <input type="number" name="idAula"> <br>
    <label for="">PISO:</label>
    <input type="number" name="piso"> <br>
    <label for="">CANTIDAD DE EQUIPOS:</label>
    <input type="number" name="cantidad_equipos"> <br>
    <label for="">DENOMINATIVO:</label>
    <input type="text" name="denominativo"> <br>
    
    <button type="submit" name="crear">GUARDAR</button>
</form>