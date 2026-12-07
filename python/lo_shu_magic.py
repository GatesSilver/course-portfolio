#Author Name: Steve Gray
#Purpose: Verify Magic Square



potential_square = [[0,0,0,0], [0,0,0,0], [0,0,0,0], [0,0,0,0]]
for x in range(4):
    for y in range(4):
        
        potential_square[x][y] = int(input("Enter column " + str(x+1) + " row " + str(y+1) + ": "))
        
row_one, row_two, row_three, row_four = 0, 0, 0,0
for x in range(4):
 row_one += potential_square[0][x]
for x in range(4):
 row_two += potential_square[1][x]
for x in range(4):
 row_three += potential_square[2][x]
for x in range(4):
 row_four += potential_square[3][x]

col_one, col_two, col_three, col_four = 0, 0, 0,0
for x in range(4):
 col_one += potential_square[x][0]
for x in range(4):
 col_two += potential_square[x][1]
for x in range(4):
 col_three += potential_square[x][2]
for x in range(4):
 col_four += potential_square[x][3]

diag_one, diag_two = 0, 0
for x in range(4):
    diag_one += potential_square[x][x]
diag_two += potential_square[3][0] + potential_square[2][1] + potential_square[1][2] + potential_square[0][3]

if (row_one == row_two == row_three == row_four == col_one == col_two == col_three == col_four == diag_one == diag_two):
    print("Correct Magic Square!")
else:
    print ("Not a Magic Square!")
