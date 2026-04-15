-- Add soft delete capability to tasks table
ALTER TABLE tasks ADD COLUMN deleted BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE tasks ADD COLUMN deleted_at TIMESTAMP;
