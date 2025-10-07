
n, m, k = map(int, input().split())

a = list(map(int, input().split()))
b = list(map(int, input().split()))

a.sort()
b.sort()

count = 0
aptr = 0
bptr = 0

while aptr < n and bptr < m:
    if b[bptr] < a[aptr] - k:
        bptr += 1
    elif b[bptr] > a[aptr] + k:
        aptr += 1
    else:
        count += 1
        aptr += 1
        bptr += 1

print(count)
