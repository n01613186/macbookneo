INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Air 13-inch M2',
'MACBOOK_AIR',
'M2',
13.6,
16,
256,
999.99,
18,
'AVAILABLE',
'Lightweight MacBook Air with the M2 chip, designed for school, productivity, and everyday use.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Air 13-inch M2'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Air 13-inch M3',
'MACBOOK_AIR',
'M3',
13.6,
16,
512,
1199.99,
10,
'AVAILABLE',
'Portable MacBook Air with the M3 chip, 16 GB of memory, and 512 GB of storage.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Air 13-inch M3'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Air 15-inch M3',
'MACBOOK_AIR',
'M3',
15.3,
16,
512,
1299.99,
6,
'LOW_STOCK',
'Large-screen MacBook Air with the M3 chip for productivity, studying, and entertainment.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Air 15-inch M3'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Air 13-inch M4',
'MACBOOK_AIR',
'M4',
13.6,
16,
512,
1399.99,
14,
'AVAILABLE',
'Compact MacBook Air powered by the M4 chip with excellent portability and everyday performance.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Air 13-inch M4'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Pro 14-inch M4',
'MACBOOK_PRO',
'M4',
14.2,
16,
512,
1599.99,
9,
'AVAILABLE',
'MacBook Pro with the M4 chip designed for programming, productivity, and creative workloads.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Pro 14-inch M4'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Pro 14-inch M4 Pro',
'MACBOOK_PRO',
'M4_PRO',
14.2,
24,
1024,
2199.99,
5,
'LOW_STOCK',
'High-performance MacBook Pro with the M4 Pro chip, 24 GB of memory, and 1 TB of storage.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Pro 14-inch M4 Pro'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Pro 16-inch M4 Pro',
'MACBOOK_PRO',
'M4_PRO',
16.2,
24,
1024,
2499.99,
7,
'AVAILABLE',
'Large-screen MacBook Pro with the M4 Pro chip for demanding professional and development workloads.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Pro 16-inch M4 Pro'
);


INSERT INTO products
(name, category, chip, screen_size, memory_gb, storage_gb,
 price, stock_quantity, status, description, created_at)
SELECT
'MacBook Pro 16-inch M4 Max',
'MACBOOK_PRO',
'M4_MAX',
16.2,
36,
2048,
3499.99,
0,
'OUT_OF_STOCK',
'Powerful MacBook Pro configuration with the M4 Max chip, 36 GB of memory, and 2 TB of storage.',
CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'MacBook Pro 16-inch M4 Max'
);