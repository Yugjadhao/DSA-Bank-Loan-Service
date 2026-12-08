INSERT IGNORE INTO agents (id,name,email,password,phone,city) VALUES
(1,'Demo DSA Agent','agent@dsa.com','agent123','9876543210','Pune'),
(2,'Rahul Sharma','rahul@dsa.com','rahul123','9876501234','Nagpur');
INSERT IGNORE INTO customers (id,name,email,phone,city) VALUES
(1,'Amit Patil','amit@example.com','9876543211','Pune'),
(2,'Neha Joshi','neha@example.com','9876543212','Mumbai'),
(3,'Rohan Verma','rohan@example.com','9876543213','Nagpur');
INSERT IGNORE INTO loan_products (id,name,category,interest_rate,tenure_months,min_amount,max_amount) VALUES
(1,'Personal Loan','PERSONAL',12.5,60,50000,1500000),
(2,'Home Loan','HOME',8.5,240,500000,8000000),
(3,'Car Loan','VEHICLE',9.25,84,100000,2500000),
(4,'Business Loan','BUSINESS',13.0,60,100000,5000000);
INSERT IGNORE INTO loan_applications (id,applicant_name,phone,email,city,loan_type,loan_amount,employment_type,status,applied_on,agent_id) VALUES
(1,'Amit Patil','9876543211','amit@example.com','Pune','Personal Loan',350000,'SALARIED','PENDING','2026-12-01',1),
(2,'Neha Joshi','9876543212','neha@example.com','Mumbai','Home Loan',2500000,'SALARIED','APPROVED','2026-12-02',1);
INSERT IGNORE INTO commissions (id,application_id,agent_id,amount,payment_status,created_on) VALUES
(1,2,1,25000,'PENDING','2026-12-02');
