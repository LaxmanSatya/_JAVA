import math
print(math.factorial(3))
print(math.factorial(2))
print(math.factorial(1))

print("\n\n\n")

bits = [1, 0]

print(f"{'A':<4} | {'B':<4} | {'A & B':<7} | {'A | B':<7} | {'NOT A':<7}")
print("-" * 40)

for a in bits:
    for b in bits:
        # AND logic using if-else
        if a == 1 and b == 1:
            and_res = 1
        else:
            and_res = 0

        # OR logic using if-else
        if a == 1 or b == 1:
            or_res = 1
        else:
            or_res = 0

        # NOT logic using if-else
        if a == 1:
            not_res = 0
        else:
            not_res = 1

        print(f"{a:<4} | {b:<4} | {and_res:<7} | {or_res:<7} | {not_res:<7}")
