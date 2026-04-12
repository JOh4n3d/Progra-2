<?php
include 'db.php';

if(isset($_GET['idEditar'])){
    $idAula = $_GET['idEditar'];

    $sql = ("SELECT * FROM laboratorio WHERE idAula = $idAula");

    $resultado = $conn->query($sql);
    $laboratorio = $resultado->fetch_assoc();
}


if(isset($_POST['actualizar'])){
    $idAula = $_POST['idAula'];
    $piso = $_POST['piso'];
    $cantidad_equipos = $_POST['cantidad_equipos'];
    $denominativo = $_POST['denominativo'];

    $sql = ("UPDATE laboratorio SET piso = '$piso', cantidad_equipos = '$cantidad_equipos', denominativo = '$denominativo' WHERE idAula = '$idAula'"); 

    $conn->query($sql);

    header("Location: index.php");
}
?>

<h2>Actualizar laboratorio</h2>
<form action="" method="POST">
    <label for="">ID:</label>
    <input type="number" name="idAula" value="<?php echo $laboratorio['idAula'];?>"> <br>
    <label for="">PISO:</label>
    <input type="number" name="piso" value="<?php echo $laboratorio['piso'];?>"> <br>
    <label for="">CANTIDAD DE EQUIPOS:</label>
    <input type="number" name="cantidad_equipos" value="<?php echo $laboratorio['cantidad_equipos'];?>"> <br>
    <label for="">DENOMINATIVO:</label>
    <input type="text" name="denominativo" value="<?php echo $laboratorio['denominativo'];?>"> <br>
    <label for="">Departamento:</label>
    
    <button type="submit" name="actualizar" >ACTUALIZAR</button>
</form>