import sys
rows_num = int(input("Введіть розмір квадратної матриці: "))
lst = []
filler = input("Введіть символ-заповнювач: ")
for i in range(rows_num):
    lst.append([])
    if len(filler) == 1:
        for j in range(rows_num):
            
            if j >= i and j < rows_num - i or j <= i and j >= rows_num - i - 1 :
                if j==i or j>rows_num/2:
                    lst[i].append(ord('i'))
                lst[i].append(ord(filler))
                print(chr(lst[i][j]), end=" ")
            
            else:
                lst[i].append(32)
                print(chr(lst[i][j]), end=" ")
    elif len(filler) == 0:
        print("Не введено символ-заповнювач")
        sys.exit(1)
    else:
        print("Забагато символів-заповнювачів")
        sys.exit(1)
    print()