-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 04, 2026 at 08:47 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `myproduct`
--
CREATE DATABASE IF NOT EXISTS `myproduct` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `myproduct`;

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `description` text NOT NULL,
  `stock` int(11) NOT NULL,
  `imageUrl` text DEFAULT NULL,
  `category` varchar(50) DEFAULT NULL,
  `available` tinyint(1) DEFAULT 1,
  `stockType` varchar(20) NOT NULL DEFAULT 'Ready Stock'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`id`, `name`, `description`, `stock`, `imageUrl`, `category`, `available`, `stockType`) VALUES
(1, 'mie instan', 'enak', 20, 'mie_instan.jpg', NULL, 1, 'Ready Stock'),
(3, 'Chitato', 'Keripik kentang yang renyah dengan perpaduan rasa gurih daging panggang dan bumbu barbekyu yang khas', 10, 'chitato.jpg', NULL, 1, 'Ready Stock'),
(5, 'Permen Chacha', 'Perpaduan manis dan creamy khas cokelat susu Delfi, dengan sensasi gurih tambahan pada varian kacang', 5, 'permen_chacha.jpg', NULL, 1, 'Ready Stock'),
(6, 'Pocky Strawberry', 'Memiliki aroma buah stroberi yang manis dengan rasa krim susu stroberi yang enak', 15, 'pocky_strawberry.jpg', NULL, 1, 'Ready Stock'),
(8, 'silverqueen', 'coklat dengan perpaduan kacang almond yang lezat', 5, NULL, NULL, 1, 'Ready Stock'),
(9, 'ultramilk', 'susu sapi segar, enak Dan creamy', 15, NULL, NULL, 1, 'Ready Stock'),
(10, 'Teh Pucuk', 'daun teh alami yang segar', 5, NULL, NULL, 1, 'Ready Stock'),
(11, 'mie ayam', 'Mie yang kenyal dengan perpaduan ayam yang gurih', 10, NULL, 'Makanan', 1, 'Ready Stock'),
(12, 'Bolu gulung', 'Bolu dengan tekstur yang soft dan manis yang pas', 5, NULL, 'Makanan', 1, 'Pre-Order');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
