#Author Name: Steve Gray
#Purpose: Fast food order

# Import necessary modules
import tkinter
import tkinter.messagebox

# Create class for window creation via instance creation
class FastFood:
    # Constructor
    def __init__(self):
        # Main window
        self.base = tkinter.Tk()
        # Checkbox value variables
        self.cb1i = tkinter.IntVar()
        self.cb2i = tkinter.IntVar()
        self.cb3i = tkinter.IntVar()
        self.cb4i = tkinter.IntVar()
        self.cb5i = tkinter.IntVar()
        self.cb6i = tkinter.IntVar()
        self.cb7i = tkinter.IntVar()
        # Checkbox plus text of menu item
        self.cb1 = tkinter.Checkbutton(self.base, text='Hamburger\t\t$3.59', variable=self.cb1i)
        self.cb2 = tkinter.Checkbutton(self.base, text='Cheeseburger\t$3.97', variable=self.cb2i)
        self.cb3 = tkinter.Checkbutton(self.base, text='Bacon Cheeseburger\t$4.35', variable=self.cb3i)
        self.cb4 = tkinter.Checkbutton(self.base, text='Hot Dog\t\t$1.95', variable=self.cb4i)
        self.cb5 = tkinter.Checkbutton(self.base, text='Fries\t\t$2.79', variable=self.cb5i)
        self.cb6 = tkinter.Checkbutton(self.base, text='Shake\t\t$3.15', variable=self.cb6i)
        self.cb7 = tkinter.Checkbutton(self.base, text='Soda\t\t$1.86', variable=self.cb7i)
        # Entry element for an instructions textbox
        self.special = tkinter.Entry(self.base)
        # Order and quit buttons
        self.order = tkinter.Button(self.base, text='Order', command=self.detail)
        self.quit = tkinter.Button(self.base, text='Quit',command=self.base.destroy)
        # Pack all elements to make them visible
        self.cb1.pack()
        self.cb2.pack()
        self.cb3.pack()
        self.cb4.pack()
        self.cb5.pack()
        self.cb6.pack()
        self.cb7.pack()
        self.order.pack()
        self.special.pack()
        self.quit.pack()
        # Run the main loop
        tkinter.mainloop()


        # Method which runs messagebox.showinfo. Triggered by Order button.
    def detail(self):
        # Order total and message variables
        order_total = 0.0
        order_message = "You ordered:\n----------------------------------\n"
        # Check if boxes are checked and if so, add to message and total.
        if self.cb1i.get():
            order_message += "Hamburger\t\t\t$3.59\n"
            order_total += 3.59
        if self.cb2i.get():
            order_message += "Cheeseburger\t\t$3.97\n"
            order_total += 3.97
        if self.cb3i.get():
            order_message += "Bacon Cheeseburger\t$4.35\n"
            order_total += 4.35
        if self.cb4i.get():
            order_message += "Hot Dog\t\t\t\t$1.95\n"
            order_total += 1.95
        if self.cb5i.get():
            order_message += "Fries\t\t\t\t$2.79\n"
            order_total += 2.79
        if self.cb6i.get():
            order_message += "Shake\t\t\t\t$3.15\n"
            order_total += 3.15
        if self.cb7i.get():
            order_message += "Soda\t\t\t\t$1.86\n"
            order_total += 1.86
        order_message += "----------------------------------\nTotal\t\t$" + format(order_total, ',.2f')
        if self.special.get() != "": order_message +="\n\nSpecial instructions: " + self.special.get()
        tkinter.messagebox.showinfo('Order', order_message)

# Create a FastFood object triggering constructor and window
fast = FastFood()
