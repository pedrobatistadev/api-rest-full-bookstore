CREATE TABLE `books` (
                         `id` INT AUTO_INCREMENT PRIMARY KEY,
                         `author` varchar(100),
                         `launch_date` datetime NOT NULL,
                         `price` float(10,2) NOT NULL,
                         `title` varchar(100)
);