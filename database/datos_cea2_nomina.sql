-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: gateway01.us-east-1.prod.aws.tidbcloud.com    Database: cea2_nomina_examen
-- ------------------------------------------------------
-- Server version	8.0.11-TiDB-v8.5.3-serverless

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Dumping data for table `complemento`
--

LOCK TABLES `complemento` WRITE;
/*!40000 ALTER TABLE `complemento` DISABLE KEYS */;
INSERT INTO `complemento` VALUES (1,'Turno nocturno','Pago por trabajo nocturno'),(2,'Dia festivo','Pago por labor en festivo'),(3,'Premio por productividad','Reconocimiento por resultados'),(4,'Incentivo anual','Incentivo anual'),(5,'Viaticos de viaje','Gastos de desplazamiento'),(6,'Capacitacion tecnica','Apoyo para capacitacion'),(7,'Proyecto especial','Compensacion por proyecto'),(8,'Alimentacion','Auxilio de alimentacion'),(9,'Comida laboral','Beneficio de comida'),(10,'Compensacion por legislacion','Compensacion normativa');
/*!40000 ALTER TABLE `complemento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `contrato`
--

LOCK TABLES `contrato` WRITE;
/*!40000 ALTER TABLE `contrato` DISABLE KEYS */;
INSERT INTO `contrato` VALUES (1,1,1,'INDEFINIDO','2020-01-01',NULL,6500000.00,'ACTIVO'),(2,2,2,'INDEFINIDO','2021-03-01',NULL,4800000.00,'ACTIVO'),(3,3,3,'INDEFINIDO','2023-06-01',NULL,3200000.00,'ACTIVO'),(4,4,4,'MEDIA_JORNADA','2024-01-10',NULL,1600000.00,'ACTIVO'),(5,5,3,'INDEFINIDO','2022-05-15',NULL,3500000.00,'ACTIVO'),(6,6,5,'PRUEBA','2026-06-01',NULL,2500000.00,'ACTIVO'),(7,3,5,'INDEFINIDO','2026-07-01',NULL,3800000.00,'ACTIVO');
/*!40000 ALTER TABLE `contrato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `contrato_complemento`
--

LOCK TABLES `contrato_complemento` WRITE;
/*!40000 ALTER TABLE `contrato_complemento` DISABLE KEYS */;
INSERT INTO `contrato_complemento` VALUES (1,1,250000.00),(1,2,180000.00),(1,3,500000.00),(2,4,300000.00),(2,5,200000.00),(3,6,150000.00),(3,7,400000.00),(4,8,180000.00),(5,9,120000.00),(6,10,250000.00);
/*!40000 ALTER TABLE `contrato_complemento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `deduccion`
--

LOCK TABLES `deduccion` WRITE;
/*!40000 ALTER TABLE `deduccion` DISABLE KEYS */;
INSERT INTO `deduccion` VALUES (1,'Adelanto de sueldo','FIJO',200000.00),(2,'Libranza','FIJO',150000.00),(3,'Penalizacion administrativa','FIJO',100000.00),(4,'Seguro de vida','FIJO',80000.00),(5,'Salud','PORCENTAJE',4.00),(6,'Descuento por legislacion','FIJO',50000.00);
/*!40000 ALTER TABLE `deduccion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `departamento`
--

LOCK TABLES `departamento` WRITE;
/*!40000 ALTER TABLE `departamento` DISABLE KEYS */;
INSERT INTO `departamento` VALUES (4,'Contabilidad'),(3,'Recursos Humanos'),(2,'Sede Norte'),(1,'Sede Principal');
/*!40000 ALTER TABLE `departamento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `empleado`
--

LOCK TABLES `empleado` WRITE;
/*!40000 ALTER TABLE `empleado` DISABLE KEYS */;
INSERT INTO `empleado` VALUES (1,'10010001','Carlos','Martinez','1965-04-10','2010-01-15','Calle 10','3001111111','carlos@example.com',1),(2,'10010002','Maria','Gomez','1970-08-20','2012-03-01','Calle 20','3002222222','maria@example.com',2),(3,'10010003','Luis','Rodriguez','1985-02-14','2018-06-01','Calle 30','3003333333','luis@example.com',3),(4,'10010004','Ana','Perez','1990-11-05','2020-01-10','Calle 40','3004444444','ana@example.com',4),(5,'10010005','Pedro','Ramirez','1960-09-12','2008-05-15','Calle 50','3005555555','pedro@example.com',1),(6,'10010006','Sofia','Herrera','1995-06-18','2022-02-01','Calle 60','3006666666','sofia@example.com',2);
/*!40000 ALTER TABLE `empleado` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `nomina`
--

LOCK TABLES `nomina` WRITE;
/*!40000 ALTER TABLE `nomina` DISABLE KEYS */;
INSERT INTO `nomina` VALUES (1,1,2026,10,'2026-10-30',7000000.00,300000.00,6700000.00),(2,2,2026,10,'2026-10-30',5100000.00,230000.00,4870000.00),(3,3,2026,10,'2026-10-30',3500000.00,100000.00,3400000.00),(4,4,2026,10,'2026-10-30',1600000.00,80000.00,1520000.00),(5,5,2026,11,'2026-11-30',3800000.00,150000.00,3650000.00);
/*!40000 ALTER TABLE `nomina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `nomina_deduccion`
--

LOCK TABLES `nomina_deduccion` WRITE;
/*!40000 ALTER TABLE `nomina_deduccion` DISABLE KEYS */;
INSERT INTO `nomina_deduccion` VALUES (1,1,200000.00),(1,4,80000.00),(2,2,150000.00),(2,5,80000.00),(3,3,100000.00),(4,5,80000.00),(5,4,100000.00),(5,6,50000.00);
/*!40000 ALTER TABLE `nomina_deduccion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `puesto`
--

LOCK TABLES `puesto` WRITE;
/*!40000 ALTER TABLE `puesto` DISABLE KEYS */;
INSERT INTO `puesto` VALUES (1,'Gerente General','Direccion general'),(2,'Jefe de Recursos Humanos','Gestion de personal'),(3,'Analista Contable','Analisis contable'),(4,'Auxiliar Administrativo','Apoyo administrativo'),(5,'Tecnico de Sistemas','Soporte tecnologico');
/*!40000 ALTER TABLE `puesto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `trienio`
--

LOCK TABLES `trienio` WRITE;
/*!40000 ALTER TABLE `trienio` DISABLE KEYS */;
INSERT INTO `trienio` VALUES (1,1,1,'2026-09-15',300000.00),(2,1,2,'2026-10-15',350000.00),(3,2,1,'2026-11-10',250000.00),(4,3,1,'2025-06-01',200000.00),(5,5,1,'2026-10-20',220000.00);
/*!40000 ALTER TABLE `trienio` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-04  3:35:56
