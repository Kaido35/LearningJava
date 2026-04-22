def apply_discount(price, discount):
    if not isinstance(price, (int, float)):
        print("The price should be a number")
        return
    elif not isinstance(discount, (int, float)):
        print("The discount should be a number")
        return
    elif price <= 0:
        print("The price should be greater than 0")
        return
    elif discount < 0 or discount > 100:
        print("The discount should be between 0 and 100")
        return

    return price - discount/100 * price

price = float(input())
discount = float(input())
print(apply_discount(price, discount))