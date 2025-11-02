/*
SQLyog Enterprise - MySQL GUI v8.02 RC
MySQL - 5.5.5-10.4.17-MariaDB : Database - hotel
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/`hotel` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `hotel`;

/*Table structure for table `accountantdata` */

DROP TABLE IF EXISTS `accountantdata`;

CREATE TABLE `accountantdata` (
  `name` varchar(200) DEFAULT NULL,
  `contact` varchar(200) DEFAULT NULL,
  `email` varchar(200) NOT NULL,
  `address` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `accountantdata` */

insert  into `accountantdata`(`name`,`contact`,`email`,`address`) values ('Tanvi Singhal','9638527410','t@gmail.com','Delhi');

/*Table structure for table `admindata` */

DROP TABLE IF EXISTS `admindata`;

CREATE TABLE `admindata` (
  `name` varchar(200) DEFAULT NULL,
  `contact` varchar(200) DEFAULT NULL,
  `email` varchar(200) NOT NULL,
  `address` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `admindata` */

insert  into `admindata`(`name`,`contact`,`email`,`address`) values ('Yash Sharma','9638527410','y@gmail.com','Kota');

/*Table structure for table `customerdata` */

DROP TABLE IF EXISTS `customerdata`;

CREATE TABLE `customerdata` (
  `name` varchar(200) DEFAULT NULL,
  `contact` varchar(200) DEFAULT NULL,
  `email` varchar(200) NOT NULL,
  `address` varchar(200) DEFAULT NULL,
  `cdate` varchar(200) DEFAULT NULL,
  `ctime` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `customerdata` */

insert  into `customerdata`(`name`,`contact`,`email`,`address`,`cdate`,`ctime`) values ('Ekta','324242334','e@gmail.com','kota','23-09-2025','11:09');

/*Table structure for table `logindata` */

DROP TABLE IF EXISTS `logindata`;

CREATE TABLE `logindata` (
  `email` varchar(200) NOT NULL,
  `pass` varchar(200) DEFAULT NULL,
  `usertype` varchar(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `logindata` */

insert  into `logindata`(`email`,`pass`,`usertype`) values ('t@gmail.com','tt','Accountant'),('y@gmail.com','yy','Admin'),('k@gmail.com','k','Customer'),('e@gmail.com','e','Customer');

/*Table structure for table `materialdata` */

DROP TABLE IF EXISTS `materialdata`;

CREATE TABLE `materialdata` (
  `name` varchar(200) DEFAULT NULL,
  `type` varchar(200) NOT NULL,
  `sname` varchar(200) DEFAULT NULL,
  `address` varchar(200) DEFAULT NULL,
  `contact` varchar(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `materialdata` */

insert  into `materialdata`(`name`,`type`,`sname`,`address`,`contact`) values ('Potato','Vegetables','Raj Grocery','Dadabari','789456123'),('Tomato','Vegetables','Raj Grocery','Dadabari','789456123'),('Onion','Vegetables','Raj Grocery','Dadabari','789456123');

/*Table structure for table `orders` */

DROP TABLE IF EXISTS `orders`;

CREATE TABLE `orders` (
  `name` varchar(200) DEFAULT NULL,
  `contact` varchar(200) DEFAULT NULL,
  `email` varchar(200) DEFAULT NULL,
  `fname` varchar(200) DEFAULT NULL,
  `ftype` varchar(200) DEFAULT NULL,
  `amount` varchar(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*Data for the table `orders` */

insert  into `orders`(`name`,`contact`,`email`,`fname`,`ftype`,`amount`) values ('Khushwant','1213243445','k@gmail.com','Burger','Fast Food','21323');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
