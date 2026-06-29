CREATE DATABASE restaurant_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE restaurant_db;

-- =======================================================
-- 1. QUẢN LÝ TÀI KHOẢN & NHÂN SỰ
-- =======================================================
CREATE TABLE accounts(
    account_id INT AUTO_INCREMENT,
    phone VARCHAR(15) NOT NULL UNIQUE,
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('customer', 'staff', 'admin') NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_accounts PRIMARY KEY (account_id)
);

CREATE TABLE customer_profiles(
    account_id INT,
    full_name VARCHAR(100) NOT NULL,
    loyalty_points INT DEFAULT 0,
    membership_tier ENUM('bronze', 'silver', 'gold', 'diamond') DEFAULT 'bronze',
    CONSTRAINT pk_customer_profiles PRIMARY KEY (account_id),
    CONSTRAINT fk_customer_account FOREIGN KEY (account_id) REFERENCES accounts(account_id) ON DELETE RESTRICT
);

CREATE TABLE staff_profiles(
    account_id INT,
    full_name VARCHAR(100) NOT NULL,
    position ENUM('manager', 'cashier', 'waiter', 'chef') NOT NULL,
    hire_date DATE NOT NULL,
    salary_rate DECIMAL(10,2) DEFAULT 0,
    CONSTRAINT pk_staff_profiles PRIMARY KEY (account_id),
    CONSTRAINT fk_staff_account FOREIGN KEY (account_id) REFERENCES accounts(account_id) ON DELETE RESTRICT
);

-- =======================================================
-- 2. QUẢN LÝ SƠ ĐỒ BÀN & MENU
-- =======================================================
CREATE TABLE areas(
    area_id INT AUTO_INCREMENT,
    area_name VARCHAR(50) NOT NULL UNIQUE,
    surcharge_percent DECIMAL(5,2) DEFAULT 0.00,
    CONSTRAINT pk_areas PRIMARY KEY (area_id)
);

CREATE TABLE restaurant_tables(
    table_id INT AUTO_INCREMENT,
    area_id INT NOT NULL,
    table_number VARCHAR(20) NOT NULL UNIQUE,
    capacity INT NOT NULL,
    status ENUM('available', 'reserved', 'occupied', 'maintenance') DEFAULT 'available',
    CONSTRAINT pk_restaurant_tables PRIMARY KEY (table_id),
    CONSTRAINT fk_table_area FOREIGN KEY (area_id) REFERENCES areas(area_id) ON DELETE RESTRICT
);

CREATE TABLE categories(
    category_id INT AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL UNIQUE,
    category_type ENUM('food', 'beverage', 'service') DEFAULT 'food',
    CONSTRAINT pk_categories PRIMARY KEY (category_id)
);

CREATE TABLE menu_items(
    item_id INT AUTO_INCREMENT,
    category_id INT NOT NULL,
    item_name VARCHAR(250) NOT NULL,
    description_item TEXT,
    price DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE COMMENT 'Dùng để tắt món realtime khi Bếp báo hết hàng',
    CONSTRAINT pk_menu_items PRIMARY KEY (item_id),
    CONSTRAINT fk_menu_category FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE RESTRICT
);

-- =======================================================
-- 3. QUẢN LÝ CA LÀM VIỆC & LOG TRẠNG THÁI ĐƠN HÀNG
-- =======================================================
CREATE TABLE shifts(
    shift_id INT AUTO_INCREMENT,
    shift_name VARCHAR(50) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    CONSTRAINT pk_shifts PRIMARY KEY (shift_id)
);

CREATE TABLE staff_shifts (
    staff_shift_id INT AUTO_INCREMENT,
    account_id INT NOT NULL,
    shift_id INT NOT NULL,
    work_date DATE NOT NULL,
    is_present BOOLEAN DEFAULT FALSE,
    CONSTRAINT pk_staff_shifts PRIMARY KEY (staff_shift_id),
    CONSTRAINT fk_staffshift_staff FOREIGN KEY (account_id) REFERENCES staff_profiles(account_id) ON DELETE CASCADE,
    CONSTRAINT fk_staffshift_shift FOREIGN KEY (shift_id) REFERENCES shifts(shift_id) ON DELETE CASCADE,
    CONSTRAINT uq_staff_shift UNIQUE (account_id, shift_id, work_date)
);

-- =======================================================
-- 4. QUẢN LÝ KHUYẾN MÃI (VOUCHER)
-- =======================================================
CREATE TABLE vouchers(
    voucher_id INT AUTO_INCREMENT,
    code_discount VARCHAR(50) NOT NULL UNIQUE,
    discount_value DECIMAL(10,2) NOT NULL,
    discount_type ENUM('percentage', 'fixed_amount') DEFAULT 'percentage',
    point_cost INT DEFAULT 0,
    min_order_value DECIMAL(12,2) DEFAULT 0,
    usage_limit INT NULL,
    used_count INT DEFAULT 0,
    expiry_date DATE NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    CONSTRAINT pk_vouchers PRIMARY KEY (voucher_id)
);

CREATE TABLE customer_vouchers (
    customer_voucher_id INT AUTO_INCREMENT,
    account_id INT NOT NULL,
    voucher_id INT NOT NULL,
    status ENUM('unused', 'used', 'expired') DEFAULT 'unused',
    acquired_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    used_at TIMESTAMP NULL,
    CONSTRAINT pk_customer_vouchers PRIMARY KEY (customer_voucher_id),
    CONSTRAINT fk_cv_customer FOREIGN KEY (account_id) REFERENCES customer_profiles(account_id) ON DELETE CASCADE,
    CONSTRAINT fk_cv_voucher FOREIGN KEY (voucher_id) REFERENCES vouchers(voucher_id) ON DELETE CASCADE
);

-- =======================================================
-- 5. NGHIỆP VỤ CỐT LÕI: ORDER & THANH TOÁN
-- =======================================================
CREATE TABLE orders (
    order_id INT AUTO_INCREMENT,
    customer_account_id INT NULL COMMENT 'NULL nếu là khách vãng lai',
    table_id INT NULL COMMENT 'NULL nếu là đơn Delivery',
    opened_by_staff_id INT NULL,
    order_type ENUM('walk_in', 'reservation', 'delivery') DEFAULT 'walk_in',
    reservation_time DATETIME NULL,
    guest_count INT NOT NULL DEFAULT 1,
    status ENUM('pending', 'seated', 'completed', 'cancelled') DEFAULT 'seated',
    special_request TEXT,
    delivery_address VARCHAR(255) NULL,
    delivery_phone VARCHAR(15) NULL,
    delivery_status ENUM('preparing', 'delivering', 'delivered', 'failed') NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_orders PRIMARY KEY (order_id),
    CONSTRAINT fk_order_customer FOREIGN KEY (customer_account_id) REFERENCES customer_profiles(account_id) ON DELETE SET NULL,
    CONSTRAINT fk_order_table FOREIGN KEY (table_id) REFERENCES restaurant_tables(table_id) ON DELETE SET NULL,
    CONSTRAINT fk_order_staff FOREIGN KEY (opened_by_staff_id) REFERENCES staff_profiles(account_id) ON DELETE SET NULL
);

CREATE TABLE order_status_logs (
    log_id INT AUTO_INCREMENT,
    order_id INT NOT NULL,
    status ENUM('pending', 'preparing', 'delivering', 'delivered', 'failed', 'cancelled') NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by_staff_id INT NULL,
    note VARCHAR(255) NULL,
    CONSTRAINT pk_order_logs PRIMARY KEY (log_id),
    CONSTRAINT fk_log_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    CONSTRAINT fk_log_staff FOREIGN KEY (updated_by_staff_id) REFERENCES staff_profiles(account_id) ON DELETE SET NULL
);

CREATE TABLE invoices (
    invoice_id INT AUTO_INCREMENT,
    order_id INT NOT NULL,
    customer_voucher_id INT NULL,
    sub_total DECIMAL(12,2) NOT NULL,
    surcharge_amount DECIMAL(12,2) DEFAULT 0,
    discount_amount DECIMAL(12,2) DEFAULT 0,
    final_total DECIMAL(12,2) NOT NULL,
    payment_status ENUM('unpaid', 'deposit_paid', 'fully_paid', 'refunded') DEFAULT 'unpaid',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_invoices PRIMARY KEY (invoice_id),
    CONSTRAINT fk_invoice_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    CONSTRAINT fk_invoice_voucher FOREIGN KEY (customer_voucher_id) REFERENCES customer_vouchers(customer_voucher_id) ON DELETE SET NULL
);

CREATE TABLE order_details (
    detail_id INT AUTO_INCREMENT,
    order_id INT NOT NULL,
    invoice_id INT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    price_at_time DECIMAL(10,2) NOT NULL,
    served_status ENUM('pending', 'cooking', 'served') DEFAULT 'pending',
    added_by_staff_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_order_details PRIMARY KEY (detail_id),
    CONSTRAINT fk_detail_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    CONSTRAINT fk_detail_invoice FOREIGN KEY (invoice_id) REFERENCES invoices(invoice_id) ON DELETE SET NULL,
    CONSTRAINT fk_detail_item FOREIGN KEY (item_id) REFERENCES menu_items(item_id) ON DELETE RESTRICT,
    CONSTRAINT fk_detail_added_by FOREIGN KEY (added_by_staff_id) REFERENCES staff_profiles(account_id) ON DELETE RESTRICT
);

CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT,
    invoice_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    payment_method ENUM('cash', 'credit_card', 'vnpay', 'momo') NOT NULL,
    payment_type ENUM('deposit', 'final_payment') NOT NULL,
    transaction_code VARCHAR(100) NULL,
    paid_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_payments PRIMARY KEY (payment_id),
    CONSTRAINT fk_payment_invoice FOREIGN KEY (invoice_id) REFERENCES invoices(invoice_id) ON DELETE CASCADE
);

CREATE TABLE point_history (
    history_id INT AUTO_INCREMENT,
    account_id INT NOT NULL,
    order_id INT NULL,
    points_changed INT NOT NULL,
    action_type ENUM('earn', 'spend', 'refund', 'admin_adjustment') NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_point_history PRIMARY KEY (history_id),
    CONSTRAINT fk_pointhistory_customer FOREIGN KEY (account_id) REFERENCES customer_profiles(account_id) ON DELETE CASCADE,
    CONSTRAINT fk_pointhistory_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE SET NULL
);

-- Dùng để tìm nhanh đơn hàng theo thời gian (khi Admin xem báo cáo doanh thu)
CREATE INDEX idx_order_created_at ON orders(created_at);

-- Dùng để tìm nhanh lịch sử điểm thưởng của khách hàng
CREATE INDEX idx_point_history_account ON point_history(account_id);

-- Dùng để tìm nhanh các chi tiết đơn hàng thuộc về một hóa đơn cụ thể (tối ưu khi tách bill)
CREATE INDEX idx_order_details_invoice ON order_details(invoice_id);

-- Dùng để tìm nhanh các đơn đặt bàn theo khung giờ
CREATE INDEX idx_order_reservation_time ON orders(reservation_time);