-- Insert sample loans
INSERT INTO loans (id, user_id, loan_number, principal_amount, interest_rate, term_months, status, created_at, updated_at) VALUES
('loan-1', 'user-1', 'LN-2024-001', 250000.00, 0.0425, 360, 'ACTIVE', datetime('now', '-180 days'), datetime('now', '-180 days')),
('loan-2', 'user-1', 'LN-2024-002', 35000.00, 0.0599, 60, 'ACTIVE', datetime('now', '-90 days'), datetime('now', '-90 days')),
('loan-3', 'user-2', 'LN-2024-003', 150000.00, 0.0375, 240, 'ACTIVE', datetime('now', '-120 days'), datetime('now', '-120 days'));

-- Insert sample loan payments
INSERT INTO loan_payments (id, loan_id, amount, principal_amount, interest_amount, payment_type, payment_date, status, reference_number, created_at) VALUES
('pay-1', 'loan-1', 1229.85, 344.60, 885.25, 'MONTHLY', datetime('now', '-150 days'), 'COMPLETED', 'REF-001', datetime('now', '-150 days')),
('pay-2', 'loan-1', 1229.85, 345.82, 884.03, 'MONTHLY', datetime('now', '-120 days'), 'COMPLETED', 'REF-002', datetime('now', '-120 days')),
('pay-3', 'loan-1', 1229.85, 347.04, 882.81, 'MONTHLY', datetime('now', '-90 days'), 'COMPLETED', 'REF-003', datetime('now', '-90 days')),
('pay-4', 'loan-1', 5000.00, 5000.00, 0.00, 'EXTRA', datetime('now', '-85 days'), 'COMPLETED', 'REF-004', datetime('now', '-85 days')),
('pay-5', 'loan-1', 1229.85, 348.27, 881.58, 'MONTHLY', datetime('now', '-60 days'), 'COMPLETED', 'REF-005', datetime('now', '-60 days')),
('pay-6', 'loan-1', 1229.85, 349.50, 880.35, 'MONTHLY', datetime('now', '-30 days'), 'COMPLETED', 'REF-006', datetime('now', '-30 days')),
('pay-7', 'loan-2', 660.49, 485.66, 174.83, 'MONTHLY', datetime('now', '-60 days'), 'COMPLETED', 'REF-007', datetime('now', '-60 days')),
('pay-8', 'loan-2', 660.49, 488.08, 172.41, 'MONTHLY', datetime('now', '-30 days'), 'COMPLETED', 'REF-008', datetime('now', '-30 days')),
('pay-9', 'loan-3', 878.54, 410.04, 468.50, 'MONTHLY', datetime('now', '-90 days'), 'COMPLETED', 'REF-009', datetime('now', '-90 days')),
('pay-10', 'loan-3', 878.54, 411.32, 467.22, 'MONTHLY', datetime('now', '-60 days'), 'COMPLETED', 'REF-010', datetime('now', '-60 days')),
('pay-11', 'loan-3', 2000.00, 2000.00, 0.00, 'EXTRA', datetime('now', '-45 days'), 'COMPLETED', 'REF-011', datetime('now', '-45 days')),
('pay-12', 'loan-3', 878.54, 412.61, 465.93, 'MONTHLY', datetime('now', '-30 days'), 'COMPLETED', 'REF-012', datetime('now', '-30 days'));
