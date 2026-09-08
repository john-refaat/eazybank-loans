CREATE TABLE IF NOT EXISTS `loans` (
    `loan_id` BIGINT NOT NULL AUTO_INCREMENT,
    `phone_number` varchar(15) UNIQUE NOT NULL,
    `loan_number` varchar(100) UNIQUE NOT NULL,
    `loan_type` varchar(100) NOT NULL,
    `total_loan` DECIMAL(15, 4) NOT NULL,
    `amount_paid` DECIMAL(15, 4) NOT NULL,
    `outstanding_amount` DECIMAL(15, 4) NOT NULL,
    `created_at` TIMESTAMP NOT NULL,
    `created_by` varchar(20) NOT NULL,
    `updated_at` TIMESTAMP DEFAULT NULL,
    `updated_by` varchar(20) DEFAULT NULL,
    PRIMARY KEY (`loan_id`)
);
