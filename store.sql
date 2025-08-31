-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: mystore
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `accounts`
--

DROP TABLE IF EXISTS `accounts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `accounts` (
  `IdAcc` int NOT NULL AUTO_INCREMENT,
  `Name` varchar(45) NOT NULL,
  `Password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`IdAcc`),
  UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `accounts`
--

LOCK TABLES `accounts` WRITE;
/*!40000 ALTER TABLE `accounts` DISABLE KEYS */;
INSERT INTO `accounts` VALUES (5,'user2','$2a$10$WEM/IF458kTJvDRKCV/bKOCijdmPFGtOK2kyLQT/Bl88y//m0rpBW'),(6,'user','$2a$10$mPjd2AZINdhydDCG2qI4NerEf3ddw.0kPLcKPhB7i3GBPac3lrGuu'),(7,'kosta','$2a$10$PUTedLIRrAmiYJYz/uibleTNPPA7gMlaBAFMQDI6qoxRUcrE9WA8C'),(8,'aa','$2a$10$2S97LgLu83kZpFu5D2QCNeaU/sP9.Ybom.ZR8ZmcwH9YLa/sw1VB2'),(9,'bb','$2a$10$3VHZ2RWCWOVsSAJv0IKzFOYLv7sw8mubQRxb4SLTPSq5asFf.63Ny'),(10,'aasfg','$2a$10$FiTbmbnqKr2TvMOOLcFClespZUVcnNAtswndDC4wo6txKjI5B8Xb.'),(11,'dsgdfg','$2a$10$./EYaRRHJv5K7.MfEI4.D.JJHgVIgbLC236Zb2lNI.aTCFAMS6O4W'),(12,'aaaa','$2a$10$5pmmfPG5QWz5ZUtiVtM41Opaz17Kb1xxRYTyTJhtLe1Sv.j7HvZYS'),(13,'HiGoogle','$2a$10$RTghdP/W9UHY.j/kXiNOFuz91XCr02crg.ZqHdFuMHqLuVfYWs1P2'),(14,'sadasdas','$2a$10$XM44eMbrj9s0nJ7nNeWkKeZztS9HbuB8cgBy.DFu5U0q3J4Ha8K0G'),(15,'dasdsad','$2a$10$4o.1DjGoAPOCKiDjd2IM7OiEXRfc5s5HLENYpmvDrrau.RbxlQhwO'),(16,'test a','$2a$10$sokWhoSIKj9JP/bkuiGs4ehWfAp6TiKqy7awIz1G0.aQ6jWUD7osa'),(17,'dsada','$2a$10$hSy6EhCx.ZAErMNeM4e4j.cjQEAsAhVaOrhJHe1NJPNOgbDxqTUf2'),(18,'ja','$2a$10$apUwn1rejI4YtKcnMksw4.Dt7agmdkArOD/wQB61vfCz1LsKMLjiK'),(19,'safgasd','$2a$10$y7nXJ/akh83WOj/rRARdm.02PM8dz/SiKHcru5U7/96tFjJqUo9qK'),(20,'aaa','$2a$10$gu43Fg71LvZnGBvTpbw2du.tEziR3ip02XNK1skQ12WT3tAvzi.5G'),(21,'hallo123','$2a$10$sk/ccCznXQSrsw4WePXv3Ow45T7/t6WEINkLDFmteD4rBxdmv2Usa'),(22,'test1','$2a$10$grTN81llg70tOZBqsv0QzulUFnK/aGXacwUOgfinayDxzd5AGTMne'),(23,'test2','$2a$10$TWn6nPMKebXX5hO2pksstO82wtKL7m0EnUgxPnDh53prfAFgtrnna'),(24,'test3','$2a$10$9jmksvSpPR8i644rtrDrAOKEjd6ucUMlXxmvO0Mvb6UlSiFurOBCG'),(25,'test22','$2a$10$SjUIUd2d2PehYm3ErXNXBe1f31tsVxbE3w552hhajIfklG8S2adPK');
/*!40000 ALTER TABLE `accounts` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `addresses`
--

DROP TABLE IF EXISTS `addresses`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `addresses` (
  `Id` int NOT NULL AUTO_INCREMENT,
  `Number` int NOT NULL,
  `Street` varchar(45) NOT NULL,
  `Postcode` varchar(45) NOT NULL,
  PRIMARY KEY (`Id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `addresses`
--

LOCK TABLES `addresses` WRITE;
/*!40000 ALTER TABLE `addresses` DISABLE KEYS */;
INSERT INTO `addresses` VALUES (1,742,'Evegreen tc','SP1'),(2,0,'Colbblestone way','BD1'),(3,22,'West street','BF1');
/*!40000 ALTER TABLE `addresses` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cart_items`
--

DROP TABLE IF EXISTS `cart_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart_items` (
  `IdCart` int NOT NULL AUTO_INCREMENT,
  `IdAcc` int NOT NULL,
  `IdProduct` int NOT NULL,
  `quantity` int NOT NULL,
  PRIMARY KEY (`IdCart`),
  KEY `IdAcc_idx` (`IdAcc`),
  KEY `IdProduct_idx` (`IdProduct`),
  CONSTRAINT `IdAcc` FOREIGN KEY (`IdAcc`) REFERENCES `accounts` (`IdAcc`),
  CONSTRAINT `IdProduct` FOREIGN KEY (`IdProduct`) REFERENCES `products` (`IdProduct`)
) ENGINE=InnoDB AUTO_INCREMENT=65 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart_items`
--

LOCK TABLES `cart_items` WRITE;
/*!40000 ALTER TABLE `cart_items` DISABLE KEYS */;
INSERT INTO `cart_items` VALUES (5,16,1,4),(6,7,1,10),(8,18,1,9),(58,24,2,1);
/*!40000 ALTER TABLE `cart_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `IdProduct` int NOT NULL AUTO_INCREMENT,
  `Name` varchar(45) NOT NULL,
  `Price` decimal(7,2) NOT NULL,
  `main_image_url` varchar(255) NOT NULL,
  `manufacturer_image_url` varchar(255) NOT NULL,
  `in_stock` tinyint DEFAULT NULL,
  PRIMARY KEY (`IdProduct`),
  UNIQUE KEY `IdProduct_UNIQUE` (`IdProduct`),
  UNIQUE KEY `Name_UNIQUE` (`Name`),
  UNIQUE KEY `main_image_url_UNIQUE` (`main_image_url`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (1,'Erdbeere',10.00,'images/erdbeere.png','images/fuchshof.jfif',1),(2,'Marmelade',6.00,'images/Marmelade.jpeg','images/fuchshof.jfif',1),(3,'Himbeere',18.00,'images/himbeere_info.png','images/fuchshof.jfif',1),(4,'Brombeere',6.00,'images/brombeer.jpg','images/fuchshof.jfif',1),(5,'Kirsche',10.00,'images/kirsche.jpeg','images/fuchshof.jfif',1),(6,'Heidelbeere',8.99,'images/heidelbeer.png','images/Spargelbauer_landerer.png',1),(7,'Wassermelone',2.89,'images/Wassermelone.jpeg','images/fuchshof.jfif',1),(8,'Mixsalat',1.20,'images/mixsalat.png','images/reichenau.png',1);
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-31 15:38:22
