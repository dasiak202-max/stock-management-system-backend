# Postman tests - Stock Management System

Base URL: http://localhost:8080

## Before Part D: enter the seed stock orders

D1 refuses past dates and forces every new order to PLACED. So enter the 10 seed stock orders
with the simple A2 version of StockOrderService (from StockOrder_files.zip) FIRST,
then replace it with the full version from this package.

## Part B
| ID | Request | Expect |
|----|---------|--------|
| B1 | GET /api/vendors/by-company-name?companyName=inyange | 2 Inyange vendors, Alice before Bosco |
| B2 | GET /api/stock-orders/by-status?status=PLACED | PLACED orders, earliest first |
| B3 | GET /api/stock-orders/between?start=2026-10-01&end=2026-10-31 | October orders by date |

## Part C
| ID | Request | Expect |
|----|---------|--------|
| C1 | GET /api/storekeepers/by-product-category?name=beverages | Storekeepers holding Beverages |
| C2 | GET /api/warehouses/free | Warehouse 4 |
| C3 | GET /api/product-categories/unused | Electronics |
| C4 | GET /api/vendors/of-storekeeper/{storekeeperId} | Each vendor once; random id gives 404 |

## Part D
| ID | Request | Expect |
|----|---------|--------|
| D1 | POST /api/stock-orders/save with "orderDate": "2026-10-01" | 400 "Stock order date cannot be in the past" |
| D1 | POST with a future date, status "RECEIVED" in the body | 201, saved as PLACED |
| D1 | Same storekeeper, same future date again | 409 "Storekeeper already has a stock order on that date" |
| D2 | PATCH /api/stock-orders/{id}/status?status=DISPATCHED on a PLACED order | 200 |
| D2 | PATCH .../status?status=PLACED on a RECEIVED order | 400 "Cannot change status from RECEIVED to PLACED" |
| D3 | PUT /api/storekeepers/{storekeeperId}/product-categories/{productCategoryId} | 200, then 409 when sent again |
| D4 | PATCH /api/storekeepers/{storekeeperId}/warehouse?warehouseNumber=4 | 200; then C2 shows the old warehouse as free |
| D4 | Move another storekeeper to warehouse 4 | 409 "That warehouse is taken by another storekeeper" |

## Part E
| ID | Request | Expect |
|----|---------|--------|
| E1 | POST /api/received-items/save?stockOrderId={RECEIVED order id} | 201 |
| E1 | Same with a PLACED order id | 400 "Received items are only for RECEIVED stock orders" |
| E2 | GET /api/received-items/vendor/VND-017 | Items of that vendor, newest first |
| E3 | DELETE /api/stock-orders/delete/{order with items} | 409 "That stock order has received items, delete them first" |
| E3 | DELETE /api/received-items/delete/{id} | 200 |

E1 body (raw, JSON):
```json
{ "productName": "Inyange water 500ml", "remarks": "Two cartons damaged, rest accepted", "quantity": 480 }
```

## Part F
| ID | Request | Expect |
|----|---------|--------|
| F1 | GET /api/stock-orders/stats/by-status | e.g. [["PLACED",4],["RECEIVED",3]] |
| F2 | PATCH /api/stock-orders/cancel-day?storekeeperId={Jean's id}&date=2026-10-20 | "N stock orders cancelled" |

## Bonus
| Request | Expect |
|---------|--------|
| GET /api/dashboard/summary | {"vendors":5,"storekeepers":3,...} |
| GET /api/stock-orders/page?page=0&size=5&sort=orderDate,desc | 5 orders plus total pages and total elements |
