-- Courier Tracking System Database Schema
-- Database: courier_system

-- Create Database
CREATE DATABASE IF NOT EXISTS courier_system;
USE courier_system;

-- Create Courier Table
CREATE TABLE IF NOT EXISTS courier (
    tracking_id VARCHAR(20) PRIMARY KEY,
    sender_name VARCHAR(50) NOT NULL,
    receiver_name VARCHAR(50) NOT NULL,
    source_location VARCHAR(50) NOT NULL,
    destination_location VARCHAR(50) NOT NULL,
    current_location VARCHAR(50) NOT NULL,
    status VARCHAR(30) NOT NULL,
    progress INT NOT NULL,
    created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_created (created_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Sample Data
INSERT INTO courier VALUES 
('TRK000001', 'John Doe', 'Jane Smith', 'Mumbai', 'Delhi', 'Mumbai', 'Packed', 10, NOW(), NOW()),
('TRK000002', 'Alice Johnson', 'Bob Wilson', 'Bangalore', 'Chennai', 'Distribution Center', 'Shipped', 30, NOW(), NOW()),
('TRK000003', 'Charlie Brown', 'Diana Prince', 'Hyderabad', 'Kolkata', 'On the way', 'In Transit', 60, NOW(), NOW());

-- View for pending deliveries
CREATE OR REPLACE VIEW pending_deliveries AS
SELECT * FROM courier WHERE status != 'Delivered';

-- View for delivered couriers
CREATE OR REPLACE VIEW delivered_couriers AS
SELECT * FROM courier WHERE status = 'Delivered';

-- Query to get statistics
-- SELECT COUNT(*) as total, 
--        SUM(CASE WHEN status = 'Delivered' THEN 1 ELSE 0 END) as delivered,
--        SUM(CASE WHEN status != 'Delivered' THEN 1 ELSE 0 END) as pending
-- FROM courier;
