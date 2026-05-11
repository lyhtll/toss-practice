CREATE TABLE products (
       id UUID PRIMARY KEY,
       name VARCHAR(255) NOT NULL,
       price INT NOT NULL,
       stock INT NOT NULL check ( stock >= 0),
       created_at TIMESTAMPTZ NOT NULL,
       updated_at TIMESTAMPTZ NOT NULL
)