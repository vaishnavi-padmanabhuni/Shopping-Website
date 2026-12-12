USE shopping_website;

INSERT INTO products (name, price, category, description, image_url)
SELECT p.name, p.price, p.category, p.description, p.image_url
FROM (
    SELECT 'Floral Summer Dress' AS name, 1299.00 AS price, 'Fashion' AS category,
           'Beautiful floral summer dress perfect for casual outings and vacations.' AS description,
           'https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?w=700' AS image_url
    UNION ALL SELECT 'Classic White Sneakers', 1899, 'Fashion',
           'Comfortable everyday sneakers with a clean and versatile design.',
           'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=700'
    UNION ALL SELECT 'Casual Denim Jacket', 2199, 'Fashion',
           'Stylish denim jacket that pairs perfectly with casual outfits.',
           'https://images.unsplash.com/photo-1543076447-215ad9ba6923?w=700'
    UNION ALL SELECT 'Elegant Handbag', 1599, 'Fashion',
           'Elegant everyday handbag with spacious compartments.',
           'https://images.unsplash.com/photo-1584917865442-de89df76afd3?w=700'
    UNION ALL SELECT 'Women Printed Kurti', 899, 'Fashion',
           'Comfortable printed kurti suitable for everyday wear.',
           'https://images.unsplash.com/photo-1583391733956-6c78276477e1?w=700'
    UNION ALL SELECT 'Wireless Headphones', 2499, 'Electronics',
           'Wireless headphones with comfortable ear cushions and clear sound.',
           'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=700'
    UNION ALL SELECT 'Smart Watch', 3299, 'Electronics',
           'Modern smartwatch for tracking daily activity and notifications.',
           'https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=700'
    UNION ALL SELECT 'Bluetooth Speaker', 1799, 'Electronics',
           'Portable Bluetooth speaker for music at home or on the go.',
           'https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=700'
    UNION ALL SELECT 'Wireless Earbuds', 1999, 'Electronics',
           'Compact wireless earbuds designed for everyday listening.',
           'https://images.unsplash.com/photo-1606220945770-b5b6c2c55bf1?w=700'
    UNION ALL SELECT 'Digital Camera', 8999, 'Electronics',
           'Compact digital camera for capturing everyday memories.',
           'https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=700'
    UNION ALL SELECT 'Luxury Face Serum', 799, 'Beauty',
           'Lightweight facial serum for a refreshing skincare routine.',
           'https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=700'
    UNION ALL SELECT 'Makeup Brush Set', 599, 'Beauty',
           'Soft makeup brushes for smooth and even application.',
           'https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?w=700'
    UNION ALL SELECT 'Moisturizing Cream', 499, 'Beauty',
           'Daily moisturizing cream for soft and hydrated skin.',
           'https://images.unsplash.com/photo-1556229010-6c3f2c9ca5f8?w=700'
    UNION ALL SELECT 'Classic Perfume', 1499, 'Beauty',
           'Elegant fragrance suitable for everyday use and special occasions.',
           'https://images.unsplash.com/photo-1541643600914-78b084683601?w=700'
    UNION ALL SELECT 'Skincare Essentials Kit', 1199, 'Beauty',
           'A convenient collection of skincare essentials for daily care.',
           'https://images.unsplash.com/photo-1556228720-195a672e8a03?w=700'
    UNION ALL SELECT 'Decorative Table Lamp', 1299, 'Home Decor',
           'Modern decorative lamp to create a warm atmosphere.',
           'https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=700'
    UNION ALL SELECT 'Ceramic Flower Vase', 699, 'Home Decor',
           'Minimal ceramic vase for flowers and stylish home decoration.',
           'https://images.unsplash.com/photo-1578500494198-246f612d3b3d?w=700'
    UNION ALL SELECT 'Indoor Green Plant', 499, 'Home Decor',
           'Beautiful indoor plant to add a refreshing touch to your room.',
           'https://images.unsplash.com/photo-1485955900006-10f4d324d411?w=700'
    UNION ALL SELECT 'Soft Cushion Set', 899, 'Home Decor',
           'Decorative soft cushions to brighten your living space.',
           'https://images.unsplash.com/photo-1584100936595-c0654b55a2e2?w=700'
    UNION ALL SELECT 'Wall Art Canvas', 1099, 'Home Decor',
           'Modern canvas wall art for a stylish interior.',
           'https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?w=700'
    UNION ALL SELECT 'Minimal Gold Necklace', 799, 'Accessories',
           'Elegant minimal necklace for everyday styling.',
           'https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?w=700'
    UNION ALL SELECT 'Classic Wrist Watch', 1799, 'Accessories',
           'Classic wristwatch with a timeless design.',
           'https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=700'
    UNION ALL SELECT 'Stylish Sunglasses', 999, 'Accessories',
           'Trendy sunglasses for everyday style and outdoor use.',
           'https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=700'
    UNION ALL SELECT 'Leather Wallet', 899, 'Accessories',
           'Compact wallet with a practical everyday design.',
           'https://images.unsplash.com/photo-1627123424574-724758594e93?w=700'
    UNION ALL SELECT 'Pearl Earrings', 599, 'Accessories',
           'Elegant pearl earrings for casual and formal occasions.',
           'https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?w=700'
    UNION ALL SELECT 'Travel Backpack', 1599, 'Accessories',
           'Spacious backpack suitable for travel, college and daily use.',
           'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=700'
    UNION ALL SELECT 'Pastel Tote Bag', 699, 'Accessories',
           'Lightweight tote bag for shopping and everyday essentials.',
           'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=700'
    UNION ALL SELECT 'Running Shoes', 2299, 'Fashion',
           'Lightweight sports shoes designed for walking and running.',
           'https://images.unsplash.com/photo-1552346154-21d32810aba3?w=700'
    UNION ALL SELECT 'Scented Candle Set', 549, 'Home Decor',
           'Decorative scented candles for a relaxing home atmosphere.',
           'https://images.unsplash.com/photo-1603006905003-be475563bc59?w=700'
    UNION ALL SELECT 'Compact Makeup Organizer', 749, 'Beauty',
           'Practical organizer to keep makeup and beauty essentials tidy.',
           'https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=700'
) AS p
WHERE NOT EXISTS (
    SELECT 1
    FROM products existing
    WHERE existing.name = p.name
);

SELECT COUNT(*) AS total_products FROM products;