# SauceDemo POM Project

This simple Maven + Selenium + TestNG project automates the SauceDemo user journey:

1. Login
2. View products
3. Add a product to the cart
4. Complete checkout

## Test cases covered

### Positive
- Successful login and checkout with a valid user
- Add a product to cart and complete the order

### Negative
- Invalid login shows an error message
- Checkout without personal details shows a required-field error
