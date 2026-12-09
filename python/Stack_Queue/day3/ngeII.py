def find_ngeII(arr):
    n = len(arr)
    nge = [-1] * n
    st = []

    for i in range(2 * n - 1, -1 , -1):

        while st and st[-1] <= arr[i % n]:
            st.pop()

        if i < n:
            nge[i] = st[-1] if st else -1

        st.append(arr[i % n])

    return nge



n = int(input("Enter the size of arr: "))

arr = list(map(int, input(f"Enter {n} elements: ").split()))

ans = find_ngeII(arr)

print("Next Greater Elements:", ans)