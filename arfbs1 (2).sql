-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 20, 2025 at 11:06 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `arfbs1`
--

-- --------------------------------------------------------

--
-- Table structure for table `apartments`
--

CREATE TABLE `apartments` (
  `id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `type` varchar(255) NOT NULL,
  `details` varchar(255) NOT NULL,
  `capacity` int(11) NOT NULL,
  `max_capacity` int(11) NOT NULL,
  `rent` decimal(10,0) NOT NULL,
  `status` enum('Available','Occupied','','') NOT NULL DEFAULT 'Available'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `apartments`
--

INSERT INTO `apartments` (`id`, `name`, `type`, `details`, `capacity`, `max_capacity`, `rent`, `status`) VALUES
(1, 'Makati Skyline Residences', '2 - Bedroom Apartment', 'Makati City, Metro Manila | 70 sq. meters (753 sq. ft.)', 0, 2, 18000, 'Occupied'),
(2, 'Cebu Heights Residences', '1 - Bedroom Apartment', 'Lahug, Cebu City | 50 sq. meters', 0, 1, 16000, 'Occupied'),
(3, 'Tagaytay Ridge Flats', '1 - Bedroom', 'Tagaytay City | 40 sq. meters', 0, 1, 15000, 'Occupied'),
(4, 'Manila Bayview Towers', '2 - Bedroom Apartment\r\n', 'Malate, Manila | 65 sq. meters', 1, 2, 19000, 'Available'),
(5, 'Quezon Prime Residences\r\n', '1 - Bedroom Apartment\r\n', 'Tomas Morato, Quezon City | 55 sq. meters', 1, 1, 18000, 'Available'),
(6, 'Pasig City Haven\r\n', '2 - Bedroom Apartment\r\n', 'Kapitolyo, Pasig City | 70 sq. meters', 1, 2, 20000, 'Available'),
(7, 'Davao Riverfront Flats\r\n', '1 - Bedroom Apartment\r\n', 'Buhangin, Davao City | 45 sq. meters', 1, 1, 17000, 'Available'),
(8, 'Bacolod Sunshine Residences\r\n', '1 - Bedroom\r\n', 'Lacson Street, Bacolod City | 35 sq. meters', 1, 1, 15000, 'Available'),
(9, 'Iloilo Greenbelt Flats\r\n', '2 - Bedroom Apartment\r\n', 'Mandurriao, Iloilo City | 60 sq. meters', 2, 2, 19000, 'Available'),
(10, 'Baguio Mountain Residences\r\n', '1 - Bedroom Apartment\r\n', 'Camp John Hay, Baguio City | 50 sq. meters', 1, 1, 18000, 'Available');

-- --------------------------------------------------------

--
-- Table structure for table `history`
--

CREATE TABLE `history` (
  `id` int(11) NOT NULL,
  `apt_id` int(11) NOT NULL,
  `tenant_id` int(11) NOT NULL,
  `layas_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `occupied_apartments`
--

CREATE TABLE `occupied_apartments` (
  `id` int(11) NOT NULL,
  `t_id` int(11) NOT NULL,
  `apartment` varchar(255) NOT NULL,
  `rent` decimal(10,2) NOT NULL,
  `name` varchar(255) NOT NULL,
  `contact` varchar(255) NOT NULL,
  `move_in` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `occupied_apartments`
--

INSERT INTO `occupied_apartments` (`id`, `t_id`, `apartment`, `rent`, `name`, `contact`, `move_in`) VALUES
(29, 26, 'Baguio Mountain Residences\r ', 18000.00, 'Elryne', '12345', 'December 02, 2024 21:25'),
(35, 28, 'Makati Skyline Residences', 18000.00, 'Jeric De Ocampo', '0987654321', 'December 04, 2024'),
(36, 30, 'Cebu Heights Residences', 16000.00, 'John Luke Reynon', '09375354272', 'December 04, 2024'),
(37, 31, 'Tagaytay Ridge Flats', 15000.00, 'Ej', '123456', 'December 04, 2024'),
(38, 31, 'Baguio Mountain Residences\r ', 18000.00, 'Ej', '123456', 'December 04, 2024'),
(39, 33, 'Davao Riverfront Flats\r ', 17000.00, 'jj', '123', 'December 04, 2024'),
(40, 30, 'Manila Bayview Towers', 19000.00, 'John Luke Reynon', '09375354272', 'December 05, 2024'),
(41, 30, 'Quezon Prime Residences\r ', 18000.00, 'John Luke Reynon', '09375354272', 'December 05, 2024'),
(42, 35, 'Pasig City Haven\r ', 20000.00, 'Maricris Barcelon', '09759865307', 'December 06, 2024'),
(43, 30, 'Makati Skyline Residences', 18000.00, 'John Luke Reynon', '09375354272', 'January 06, 2025'),
(44, 30, 'Manila Bayview Towers', 19000.00, 'John Luke Reynon', '09375354272', 'February 01, 2025'),
(45, 30, 'Tagaytay Ridge Flats', 15000.00, 'John Luke Reynon', '09375354272', 'February 01, 2025');

-- --------------------------------------------------------

--
-- Table structure for table `payment`
--

CREATE TABLE `payment` (
  `payment_id` int(11) NOT NULL,
  `tenant_id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `rent` decimal(10,2) NOT NULL,
  `balance` decimal(10,2) NOT NULL,
  `amount_paid` decimal(10,2) NOT NULL,
  `payment_date` varchar(255) NOT NULL DEFAULT current_timestamp(),
  `date_covered` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payment`
--

INSERT INTO `payment` (`payment_id`, `tenant_id`, `name`, `rent`, `balance`, `amount_paid`, `payment_date`, `date_covered`) VALUES
(19, 30, 'John Luke Reynon', 16000.00, 16000.00, 16000.00, 'December 04, 2024', '2024-12-04 to 2025-01-03'),
(20, 31, 'Ej', 15000.00, 15000.00, 15000.00, 'December 04, 2024', '2024-12-04 to 2025-01-03'),
(21, 31, 'Ej', 18000.00, 18000.00, 18000.00, 'December 04, 2024', '2024-12-04 to 2025-01-03'),
(22, 33, 'jj', 17000.00, 17000.00, 17000.00, 'December 04, 2024', '2024-12-04 to 2025-01-03'),
(23, 30, 'John Luke Reynon', 19000.00, 19000.00, 19000.00, 'December 05, 2024', '2024-12-05 to 2025-01-04'),
(24, 30, 'John Luke Reynon', 18000.00, 18000.00, 18000.00, 'December 05, 2024', '2024-12-05 to 2025-01-04'),
(25, 35, 'Maricris Barcelon', 20000.00, 20000.00, 20000.00, 'December 06, 2024', '2024-12-06 to 2025-01-05'),
(26, 30, 'John Luke Reynon', 18000.00, 18000.00, 18000.00, 'January 06, 2025', '2025-01-06 to 2025-02-05'),
(27, 30, 'John Luke Reynon', 19000.00, 19000.00, 19000.00, 'February 01, 2025', '2025-02-01 to 2025-03-03'),
(28, 30, 'John Luke Reynon', 15000.00, 15000.00, 15000.00, 'February 01, 2025', '2025-02-01 to 2025-03-03');

-- --------------------------------------------------------

--
-- Table structure for table `tenants`
--

CREATE TABLE `tenants` (
  `tid` int(11) NOT NULL,
  `name` text NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `contact_no` varchar(255) NOT NULL,
  `Address` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tenants`
--

INSERT INTO `tenants` (`tid`, `name`, `username`, `password`, `contact_no`, `Address`) VALUES
(26, 'Elryne', 'el', 'hi', '12345', 'lian'),
(28, 'Jeric De Ocampo', 'Jercs', 'jbd', '0987654321', 'Tumalim, Nasugbu, Batangas'),
(29, 'Ej Gallardo', 'EJ', '123', '1234567', 'Lian'),
(30, 'John Luke Reynon', 'Luke', '12345', '09375354272', 'Bilaran'),
(31, 'Ej', 'el', '123', '123456', 'lian'),
(32, 'El', 'el', '123', '123456', 'lian'),
(33, 'jj', 'joy', 'joy', '123', 'lian'),
(34, 'John Luke Reynon', 'Luke', '12345', '12345678', 'Bilaran'),
(35, 'Maricris Barcelon', 'mrcrs', '0909', '09759865307', 'Lian, Batangas'),
(36, 'Luke', 'Luke', '12345', '12345', 'Batangas'),
(37, 'luke', 'lukas', '12345', '12345', 'bilaran'),
(38, 'hsidnwidn', '12345', '12345', '1111', 'lian'),
(39, 'test', 'test', '123', '12345', 'Lian'),
(40, 'qwerty', 'hakdog', '123', '1111', 'Lian');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `tid` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `usertype` varchar(255) NOT NULL DEFAULT 'tenant'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `tid`, `username`, `password`, `usertype`) VALUES
(1, 1, 'ARFBS', 'arfbs.jle', 'landlord'),
(26, 26, 'el', 'hi', 'tenant'),
(28, 28, 'Jercs', 'jbd', 'tenant'),
(29, 29, 'EJ', '123', 'tenant'),
(30, 30, 'Luke', '12345', 'tenant'),
(31, 31, 'el', '123', 'tenant'),
(32, 32, 'el', '123', 'tenant'),
(33, 33, 'joy', 'joy', 'tenant'),
(34, 34, 'Luke', '12345', 'tenant'),
(35, 35, 'mrcrs', '0909', 'tenant'),
(36, 36, 'Luke', '12345', 'tenant'),
(37, 37, 'lukas', '12345', 'tenant'),
(38, 38, '12345', '12345', 'tenant'),
(39, 39, 'test', '123', 'tenant'),
(40, 40, 'hakdog', '123', 'tenant');

-- --------------------------------------------------------

--
-- Table structure for table `utility_bills`
--

CREATE TABLE `utility_bills` (
  `id` int(11) NOT NULL,
  `tenant_id` int(11) NOT NULL,
  `electricity` decimal(10,2) NOT NULL,
  `water` decimal(10,2) NOT NULL,
  `ttotal` int(11) NOT NULL,
  `payment_date` date NOT NULL DEFAULT current_timestamp(),
  `date_covered` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `utility_bills`
--

INSERT INTO `utility_bills` (`id`, `tenant_id`, `electricity`, `water`, `ttotal`, `payment_date`, `date_covered`) VALUES
(9, 26, 0.00, 0.00, 0, '2024-12-02', '2024-12-02 to 2025-01-02'),
(10, 28, 0.00, 0.00, 0, '2024-12-04', '2024-12-04 to 2025-01-03'),
(13, 30, 0.00, 0.00, 0, '2024-12-04', '2024-12-04 to 2025-01-03'),
(15, 31, 7000.00, 6000.00, 13000, '2024-12-04', '2024-12-04 to 2025-01-03'),
(17, 33, 0.00, 0.00, 0, '2024-12-04', '2024-12-04 to 2025-01-03'),
(20, 35, 0.00, 0.00, 0, '2024-12-06', '2024-12-06 to 2025-01-05');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `apartments`
--
ALTER TABLE `apartments`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `history`
--
ALTER TABLE `history`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `occupied_apartments`
--
ALTER TABLE `occupied_apartments`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `payment`
--
ALTER TABLE `payment`
  ADD PRIMARY KEY (`payment_id`),
  ADD KEY `tenant_id` (`tenant_id`);

--
-- Indexes for table `tenants`
--
ALTER TABLE `tenants`
  ADD PRIMARY KEY (`tid`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `utility_bills`
--
ALTER TABLE `utility_bills`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `tenant_id` (`tenant_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `apartments`
--
ALTER TABLE `apartments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `history`
--
ALTER TABLE `history`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `occupied_apartments`
--
ALTER TABLE `occupied_apartments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=46;

--
-- AUTO_INCREMENT for table `payment`
--
ALTER TABLE `payment`
  MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- AUTO_INCREMENT for table `tenants`
--
ALTER TABLE `tenants`
  MODIFY `tid` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT for table `utility_bills`
--
ALTER TABLE `utility_bills`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `payment`
--
ALTER TABLE `payment`
  ADD CONSTRAINT `payment_ibfk_1` FOREIGN KEY (`tenant_id`) REFERENCES `tenants` (`tid`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
