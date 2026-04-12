<?php
include 'db.php';

if(isset($_GET['idEliminar'])){
    $idAula = $_GET['idEliminar'];

    $sql = ("DELETE FROM laboratorio WHERE idAula = '$idAula'");

    $conn->query($sql);

    header("Location: index.php");
}
?>