def find_NSE(arr):
    n = len(arr)
    nse = [-1] * n
    st = []

    for i in range(0, 1, 1):
        while st and st[-1] >= arr[i]:
            st.pop()

        if st:
            nse[i] = st[-1] if st else -1

        st.append(arr[i % n])

    return nse



n = int(input("Enter the size of arr: "))

arr = list(map(int, input(f"Enter {n} elements: ").split()))

ans = find_NSE(arr)
print("Previous Smallest Element:", ans)