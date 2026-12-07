#Author Name: Steve Gray
#Purpose: Draw 9 stars, 5 circles each

import turtle #Import turtle graphics

turtle.goto(0,0) #Go to 0,0 coordinates
turtle.speed(0) #Draw faster
proper = 0 #Create Y coordinate for rows of stars / circles


def draw_circle_star():
        turtle.forward(50) #Draw forward 50
        turtle.right(144) #Turn right 144
        turtle.circle(25) #Draw a 25 radius circle


def mover():
        turtle.penup() #Don't draw
        turtle.forward(250) #Go forward 250
        turtle.pendown() #Draw


def new_row():
    turtle.penup() #Don't draw
    global proper #Refer to global variable
    proper = proper - 200 #Store down 200
    turtle.goto(0, proper) #Go down 200
    turtle.pendown() #Draw


for i in range(3): #Loop 3 times
    for i in range(3): #Loop 3 times
        for i in range(5): #Loop 5 times
            draw_circle_star() #Call draw function
        mover() #Call mover to go 250
    new_row() #Call new_row to go to new row

turtle.done() #Turtle done

