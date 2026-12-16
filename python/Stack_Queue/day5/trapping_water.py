def prefixMax(arr):
    n = len(arr)
    prefix = [0] * n

    prefix[0] = arr[0]

    for i in range(1, n):
        prefix[i] = max(prefix[i - 1], arr[i])

    return prefix


def suffixMax(arr):
    n = len(arr)
    suffix = [0] * n

    suffix[n - 1] = arr[n - 1]

    for i in range(n - 2, -1, -1):
        suffix[i] = max(suffix[i + 1], arr[i])

    return suffix


def trpWater(arr):
    n = len(arr)

    if n == 0:
        return 0

    prefix = prefixMax(arr)
    suffix = suffixMax(arr)

    total = 0

    for i in range(n):

        leftMax = prefix[i]
        rightMax = suffix[i]

        if arr[i] < leftMax and arr[i] < rightMax:
            total += min(leftMax, rightMax) - arr[i]

    return total


# Taking input
n = int(input("Enter size of arr: "))

arr = list(map(int, input(f"Enter {n} elements: ").split()))

ans = trpWater(arr)

print("Trapped Rain Water:", ans)
