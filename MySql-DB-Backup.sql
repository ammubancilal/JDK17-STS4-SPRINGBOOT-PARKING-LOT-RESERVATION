-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: parking_reservation
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `floors`
--

DROP TABLE IF EXISTS `floors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `floors` (
  `floor_id` bigint NOT NULL AUTO_INCREMENT,
  `floor_number` int NOT NULL,
  `floor_total_slots` int NOT NULL,
  `floor_available_slots` int NOT NULL,
  PRIMARY KEY (`floor_id`),
  UNIQUE KEY `floor_number_UNIQUE` (`floor_number`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `floors`
--

LOCK TABLES `floors` WRITE;
/*!40000 ALTER TABLE `floors` DISABLE KEYS */;
INSERT INTO `floors` VALUES (1,1,30,22),(2,2,30,29),(3,3,30,30),(5,4,25,24),(6,5,25,25),(13,7,25,20);
/*!40000 ALTER TABLE `floors` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `parking_slot`
--

DROP TABLE IF EXISTS `parking_slot`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `parking_slot` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `available_slots` int NOT NULL,
  `slot_name` varchar(255) DEFAULT NULL,
  `total_slots` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `parking_slot`
--

LOCK TABLES `parking_slot` WRITE;
/*!40000 ALTER TABLE `parking_slot` DISABLE KEYS */;
/*!40000 ALTER TABLE `parking_slot` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reservations`
--

DROP TABLE IF EXISTS `reservations`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reservations` (
  `reserv_id` bigint NOT NULL AUTO_INCREMENT,
  `slot_id` bigint NOT NULL,
  `reserv_vehicle_number` varchar(20) NOT NULL,
  `reserv_vehicle_type` varchar(20) NOT NULL,
  `reserv_start_time` datetime NOT NULL,
  `reserv_end_time` datetime NOT NULL,
  `reserv_total_hours` int NOT NULL,
  `reserv_total_cost` decimal(10,2) NOT NULL,
  `reserv_status` enum('BOOKED','CANCELLED') NOT NULL DEFAULT 'BOOKED',
  `reserv_created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `version` bigint DEFAULT NULL,
  PRIMARY KEY (`reserv_id`),
  KEY `reserv_slot_id_idx` (`slot_id`),
  CONSTRAINT `reserv_slot_id` FOREIGN KEY (`slot_id`) REFERENCES `slots` (`slot_id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reservations`
--

LOCK TABLES `reservations` WRITE;
/*!40000 ALTER TABLE `reservations` DISABLE KEYS */;
INSERT INTO `reservations` VALUES (1,1,'KL-05-1234','4Wheeler','2025-08-20 10:00:00','2025-08-20 12:00:00',2,60.00,'BOOKED','2025-08-19 22:52:22',NULL),(2,3,'KL-05-1237','2Wheeler','2025-08-20 22:05:12','2025-08-20 23:05:12',1,20.00,'BOOKED','2025-08-20 03:44:10',NULL),(3,4,'KL-05-1238','4Wheeler','2025-08-20 22:06:12','2025-08-20 23:08:12',2,60.00,'CANCELLED','2025-08-20 04:16:31',NULL),(7,7,'KA01AB1564','4Wheeler','2025-08-20 13:00:00','2025-08-20 16:00:00',3,60.00,'BOOKED','2025-08-20 13:13:55',NULL),(8,9,'KA01AB1564','4Wheeler','2025-08-20 17:00:00','2025-08-20 18:00:00',1,30.00,'BOOKED','2025-08-20 13:14:39',NULL),(9,11,'KA01AB1434','4Wheeler','2025-08-20 17:00:00','2025-08-20 20:00:00',3,60.00,'BOOKED','2025-08-21 00:15:05',NULL),(10,7,'KA01AB1434','4Wheeler','2025-08-20 17:00:00','2025-08-20 20:00:00',3,60.00,'BOOKED','2025-08-21 00:33:29',NULL),(11,8,'KA01AB1234','4 wheeler','2025-08-21 18:00:00','2025-08-21 20:00:00',2,60.00,'BOOKED','2025-08-21 04:34:32',0),(12,17,'KA01AB1234','4 wheeler','2025-08-21 18:00:00','2025-08-21 20:00:00',2,60.00,'BOOKED','2025-08-21 05:28:24',0),(13,27,'MH12AB1234','Car','2025-08-23 10:00:00','2025-08-23 12:00:00',2,40.00,'BOOKED','2025-08-22 00:29:34',0),(14,37,'MH12AB1234','Car','2025-08-23 10:00:00','2025-08-23 12:00:00',2,60.00,'CANCELLED','2025-08-22 01:08:03',1);
/*!40000 ALTER TABLE `reservations` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `slots`
--

DROP TABLE IF EXISTS `slots`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `slots` (
  `slot_id` bigint NOT NULL AUTO_INCREMENT,
  `floor_id` bigint NOT NULL,
  `slot_number` varchar(20) NOT NULL,
  `slot_vehicle_type` varchar(45) NOT NULL,
  `slot_isactive` bit(1) NOT NULL,
  `slot_created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `slot_rateper_hour` decimal(38,2) NOT NULL,
  PRIMARY KEY (`slot_id`),
  KEY `slot_floorid_idx` (`floor_id`),
  CONSTRAINT `slot_floorid` FOREIGN KEY (`floor_id`) REFERENCES `floors` (`floor_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=40 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `slots`
--

LOCK TABLES `slots` WRITE;
/*!40000 ALTER TABLE `slots` DISABLE KEYS */;
INSERT INTO `slots` VALUES (1,1,'A1','2wheeler',_binary '','2025-08-19 05:00:00',30.00),(3,2,'B1','Bus',_binary '','2025-08-19 05:00:00',30.00),(4,5,'F1','Car',_binary '','2025-08-20 03:55:33',20.00),(5,3,'C1','2Wheelers',_binary '','2025-08-20 03:56:34',20.00),(7,1,'A1','Car',_binary '','2025-08-20 03:59:29',20.00),(8,1,'A2','Car',_binary '','2025-08-20 03:59:55',20.00),(9,1,'A4','Bus',_binary '','2025-08-20 04:01:00',30.00),(10,1,'A5','Car',_binary '','2025-08-20 04:02:26',20.00),(11,1,'A6','Car',_binary '','2025-08-20 04:11:45',20.00),(12,1,'A7','Car',_binary '','2025-08-20 04:11:45',20.00),(13,1,'A8','Car',_binary '','2025-08-20 04:11:45',20.00),(14,1,'A9','Car',_binary '','2025-08-20 04:11:45',20.00),(15,1,'A10','Car',_binary '','2025-08-20 04:11:45',20.00),(16,1,'A11','Car',_binary '','2025-08-20 04:11:45',20.00),(17,1,'A12','Car',_binary '','2025-08-20 04:11:45',20.00),(18,1,'A13','Car',_binary '','2025-08-20 04:11:45',20.00),(19,1,'A14','Car',_binary '','2025-08-20 04:11:45',20.00),(20,1,'A15','Car',_binary '','2025-08-20 04:11:45',20.00),(21,1,'A16','Car',_binary '','2025-08-20 04:11:45',20.00),(22,1,'A17','Car',_binary '','2025-08-20 04:11:45',20.00),(23,1,'A18','Car',_binary '','2025-08-20 04:11:45',20.00),(24,1,'A19','Car',_binary '','2025-08-20 04:11:45',20.00),(25,1,'A20','Car',_binary '','2025-08-20 04:11:45',20.00),(26,1,'A21','Car',_binary '','2025-08-20 04:11:45',20.00),(27,1,'A22','Car',_binary '','2025-08-20 04:11:45',20.00),(28,1,'A23','Car',_binary '','2025-08-20 04:11:45',20.00),(29,1,'A24','Car',_binary '','2025-08-20 04:11:45',20.00),(30,1,'A25','Car',_binary '','2025-08-20 04:11:45',20.00),(31,1,'A26','Car',_binary '','2025-08-20 04:11:45',20.00),(32,1,'A27','Car',_binary '','2025-08-20 04:11:45',20.00),(33,1,'A28','Car',_binary '','2025-08-20 04:11:45',20.00),(35,1,'A30','Car',_binary '','2025-08-20 04:11:45',20.00),(36,1,'A1','4 wheeler',_binary '','2025-08-21 04:30:00',30.00),(37,2,'B1','4wheeler',_binary '','2025-08-22 04:30:00',30.00),(39,3,'C1','4wheeler',_binary '','2025-08-21 23:36:28',30.00);
/*!40000 ALTER TABLE `slots` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehicletypes`
--

DROP TABLE IF EXISTS `vehicletypes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vehicletypes` (
  `vehicletyp_id` bigint NOT NULL AUTO_INCREMENT,
  `vehicletyp_name` varchar(20) NOT NULL,
  `vehicletyp_rateper_hour` decimal(10,2) NOT NULL,
  PRIMARY KEY (`vehicletyp_id`),
  UNIQUE KEY `vehicletyp_typename_UNIQUE` (`vehicletyp_name`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehicletypes`
--

LOCK TABLES `vehicletypes` WRITE;
/*!40000 ALTER TABLE `vehicletypes` DISABLE KEYS */;
INSERT INTO `vehicletypes` VALUES (1,'4Wheeler',30.00),(2,'2Wheeler',20.00);
/*!40000 ALTER TABLE `vehicletypes` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-22  8:41:03
