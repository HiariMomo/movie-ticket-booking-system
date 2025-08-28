-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Aug 28, 2025 at 06:40 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `mtbs`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `name`, `email`, `password`) VALUES
(1, 'Kaung Kaung', 'kk@gmail.com', '00000'),
(2, 'Myat Myat', 'myat@gmail.com', '99999');

-- --------------------------------------------------------

--
-- Table structure for table `movie`
--

CREATE TABLE `movie` (
  `movie_id` int(11) NOT NULL,
  `title` varchar(50) NOT NULL,
  `description` varchar(250) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `duration` varchar(50) NOT NULL,
  `release_date` date NOT NULL,
  `image` varchar(500) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `movie`
--

INSERT INTO `movie` (`movie_id`, `title`, `description`, `genre`, `duration`, `release_date`, `image`) VALUES
(1, 'Nezha 2', 'Born to mortal parents, a rebellious young demigod uses his immense powers to battle an ancient force that\'s bent on humanity\'s destruction.', 'Fantasy/Animation', '2h 25m', '2025-01-31', 'nezha.jpg'),
(2, 'Demon Slayer: Infinity Castle', 'Tanjiro Kamado and other members of the Demon Slayer Corps find themselves in an epic battle at Infinity Castle.\n', 'Action/Adventure', '2h 36m', '2025-07-18', 'ds.jpg'),
(3, 'Superman', 'When Superman gets drawn into conflicts at home and abroad, his actions are questioned, giving tech billionaire Lex Luthor the opportunity to get the Man of Steel out of the way for good.', 'Action/Sci-fi ', '2h 10m', '2025-07-17', 'super.jpg'),
(4, 'KPop Demon Hunters', 'When K-pop superstars Rumi, Mira and Zoey aren\'t selling out stadiums or topping the Billboard charts, they\'re moonlighting as demon hunters to protect their fans from ever-present supernatural danger.', 'Music/Action', '1h 40m', '2025-06-20', 'kpop1.jpg'),
(5, 'Heads of State', 'U.S. President Will Derringer and British Prime Minister Sam Clarke have a not-so-friendly and very public rivalry. However, when Air Force One gets shot down over enemy territory, they find themselves on the run and working together', 'Action/Comedy', '1h 53m', '2025-07-02', 'hos.jpg'),
(6, 'Mission: Impossible – The Final Reckoning', 'Ethan Hunt and the IMF team race against time to find the Entity, a rogue artificial intelligence that can destroy mankind.', 'Action/Thriller', '2h 49m', '2025-05-21', 'mii.png'),
(8, 'Karate Kid: Legends', 'After moving to New York City with his mother, kung fu prodigy Li Fong struggles to let go of the past as he tries to fit in with his new classmates.', 'Family/Action', '1h 34m', '2025-05-30', 'kid.jpg'),
(15, 'Despicable Me 4', 'Gru welcomes a new member to the family, Gru Jr., who\'s intent on tormenting his dad. However, their peaceful existence soon comes crashing down when criminal  Maxime escapes from prison and vows revenge against Gru.\n', 'Family/Comedy', '1h 34m', '2025-08-22', 'me4.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `ticket`
--

CREATE TABLE `ticket` (
  `ticket_id` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  `showtime_id` int(11) NOT NULL,
  `seat_type` varchar(50) NOT NULL,
  `booking_date` date NOT NULL,
  `quantity` int(20) NOT NULL,
  `total_cost` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ticket`
--

INSERT INTO `ticket` (`ticket_id`, `uid`, `showtime_id`, `seat_type`, `booking_date`, `quantity`, `total_cost`) VALUES
(1, 1, 1, 'Normal Class', '2025-08-21', 1, '5000'),
(2, 2, 9, 'Special Class', '2025-08-21', 3, '15000'),
(3, 2, 9, 'Normal Class', '2025-08-22', 1, '5000'),
(4, 2, 11, 'Special Class', '2025-08-22', 2, '20000'),
(5, 7, 14, 'Special Class', '2025-08-22', 3, '30000'),
(6, 1, 17, 'Special Class', '2025-08-23', 2, '20000'),
(7, 4, 10, 'Normal Class', '2025-08-23', 2, '10000'),
(8, 4, 15, 'Special Class', '2025-08-23', 1, '10000'),
(9, 1, 9, 'Normal Class', '2025-08-26', 2, '10000'),
(10, 1, 10, 'Normal Class', '2025-08-27', 1, '5000'),
(11, 1, 9, 'Normal Class', '2025-08-27', 2, '10000'),
(12, 1, 11, 'Special Class', '2025-08-27', 1, '10000'),
(13, 1, 1, 'Special Class', '2025-08-28', 2, '20000'),
(14, 1, 14, 'Special Class', '2025-08-28', 3, '30000'),
(17, 1, 17, 'Special Class', '2025-08-28', 1, '10000'),
(18, 12, 15, 'Normal Class', '2025-08-28', 3, '15000'),
(19, 1, 9, 'Normal Class', '2025-08-28', 2, '10000'),
(20, 13, 17, 'Special Class', '2025-08-28', 2, '20000'),
(21, 1, 18, 'Special Class', '2025-08-28', 1, '10000'),
(22, 14, 1, 'Special Class', '2025-08-28', 3, '30000'),
(23, 1, 10, 'Special Class', '2025-08-28', 2, '20000'),
(24, 15, 22, 'Special Class', '2025-08-28', 2, '20000');

-- --------------------------------------------------------

--
-- Table structure for table `timetable`
--

CREATE TABLE `timetable` (
  `showtime_id` int(11) NOT NULL,
  `movie_id` int(11) NOT NULL,
  `showdate` date NOT NULL,
  `showtime` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `timetable`
--

INSERT INTO `timetable` (`showtime_id`, `movie_id`, `showdate`, `showtime`) VALUES
(1, 1, '2025-08-20', '4:00 PM'),
(9, 3, '2025-07-28', '10:00 AM'),
(10, 4, '2025-08-01', '1:00 PM'),
(11, 6, '2025-08-20', '4:00 PM'),
(14, 5, '2025-07-29', '10:00 AM'),
(15, 2, '2025-08-22', '4:00 PM'),
(17, 1, '2025-08-23', '7:00 PM'),
(18, 8, '2025-08-28', '1:00 PM'),
(20, 1, '2025-08-31', '4:00 PM'),
(21, 2, '2025-08-28', '7:00 PM'),
(22, 1, '2025-08-29', '1:00 PM'),
(23, 1, '2025-09-05', '7:00 PM'),
(25, 15, '2025-08-13', '4:00 PM');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `uid` int(11) NOT NULL,
  `uname` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`uid`, `uname`, `email`, `password`) VALUES
(1, 'Hein Thant', 'ht@gmail.com', '11111'),
(2, 'Aung Aung', 'aung@gmail.com', '12345'),
(3, 'Zar Ni', 'zarni@gmail.com', '55555'),
(4, 'Mg Mg', 'mg@gmail.com', '88888'),
(5, 'Kyaw Kyaw', 'kyaw@gmail.com', '99999'),
(6, 'Nann', 'nann@gmail.com', '77777'),
(7, 'Aye Aye', 'aye@gmail.com', '22222'),
(10, 'aung zaw', 'az@gmail.com', '123456'),
(12, 'Bo Bo', 'bo@gmail.com', '5678'),
(13, 'Min Min', 'min@gmail.com', '456456'),
(14, 'john doe', 'john@gmail.com', '111111'),
(15, 'Kelvin', 'ke@gmail.com', '12121');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `movie`
--
ALTER TABLE `movie`
  ADD PRIMARY KEY (`movie_id`);

--
-- Indexes for table `ticket`
--
ALTER TABLE `ticket`
  ADD PRIMARY KEY (`ticket_id`),
  ADD KEY `fk_ticket_user` (`uid`),
  ADD KEY `fk_ticket_showtime` (`showtime_id`);

--
-- Indexes for table `timetable`
--
ALTER TABLE `timetable`
  ADD PRIMARY KEY (`showtime_id`),
  ADD KEY `fk_showtime_movie` (`movie_id`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`uid`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `movie`
--
ALTER TABLE `movie`
  MODIFY `movie_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `ticket`
--
ALTER TABLE `ticket`
  MODIFY `ticket_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT for table `timetable`
--
ALTER TABLE `timetable`
  MODIFY `showtime_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `uid` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `ticket`
--
ALTER TABLE `ticket`
  ADD CONSTRAINT `fk_ticket_showtime` FOREIGN KEY (`showtime_id`) REFERENCES `timetable` (`showtime_id`),
  ADD CONSTRAINT `fk_ticket_user` FOREIGN KEY (`uid`) REFERENCES `user` (`uid`);

--
-- Constraints for table `timetable`
--
ALTER TABLE `timetable`
  ADD CONSTRAINT `fk_showtime_movie` FOREIGN KEY (`movie_id`) REFERENCES `movie` (`movie_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
