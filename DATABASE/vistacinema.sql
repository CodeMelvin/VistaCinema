-- ============================================================
-- VistaCinema — Database schema
-- Fresh install only: contains NO sample data.
-- Create your own movies (admin) and accounts (register) from the app.
-- ============================================================

CREATE DATABASE IF NOT EXISTS `vistacinema`
  DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `vistacinema`;

DROP TABLE IF EXISTS `bookings`;
DROP TABLE IF EXISTS `booked_movie`;
DROP TABLE IF EXISTS `movies`;
DROP TABLE IF EXISTS `users`;
DROP TABLE IF EXISTS `roles`;

-- ------------------------------------------------------------
-- Table `roles`
-- ------------------------------------------------------------
CREATE TABLE `roles` (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `role_name` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO `roles` (`id`, `role_name`) VALUES
(1, 'admin'),
(2, 'user');

-- ------------------------------------------------------------
-- Table `users`
-- ------------------------------------------------------------
CREATE TABLE `users` (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `email` varchar(40) NOT NULL,
  `name` varchar(40) NOT NULL,
  `password_hash` varchar(97) NOT NULL,
  `role_id` int(10) UNSIGNED DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `role_id` (`role_id`),
  CONSTRAINT `users_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Table `movies`
-- ------------------------------------------------------------
CREATE TABLE `movies` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `movie_title` varchar(255) NOT NULL,
  `genre` varchar(255) NOT NULL,
  `rating` double NOT NULL,
  `hour` int(1) NOT NULL,
  `minute` int(2) NOT NULL,
  `content_rating` varchar(20) NOT NULL,
  `description` varchar(255) NOT NULL,
  `screen` varchar(20) NOT NULL,
  `ticket_price` int(20) NOT NULL,
  `uri` varchar(255) NOT NULL,
  `poster` mediumblob NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Table `booked_movie`
-- ------------------------------------------------------------
CREATE TABLE `booked_movie` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `movie_title` varchar(255) NOT NULL,
  `screen` varchar(20) NOT NULL,
  `ticket_price` int(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ------------------------------------------------------------
-- Table `bookings`
-- ------------------------------------------------------------
CREATE TABLE `bookings` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `userid` int(10) NOT NULL,
  `booked_movie_id` int(11) NOT NULL,
  `seat` varchar(255) NOT NULL,
  `no_of_tickets` int(2) NOT NULL,
  `purchased_date` date NOT NULL,
  `booked_date` date NOT NULL,
  `showtime` varchar(10) NOT NULL,
  `total_amount` int(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
