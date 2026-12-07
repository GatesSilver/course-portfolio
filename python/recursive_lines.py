#Author Name: Steve Gray
#Purpose: Return largest number


# Import random for randint
import random

# Define recursived method used recursively
def recursived(list):
    # Store length of passed list
    length = len(list)
    if length == 1:
        return list[0]
    else:
        # Call recursived recursively
        large = recursived(list[0:length-1])
        if list[length-1] > large:
            return list[length-1]
        else:
            return large
# Create an empty list
xlist = []
# Fill empty list with ten random numbers
for count in range(10):
    xlist.append(random.randint(1, 1000))
print(xlist)
# Print largest number and its index
print(recursived(xlist), "at index", xlist.index(recursived(xlist)))

