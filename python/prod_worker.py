#Author Name: Steve Gray
#Purpose: Create and print ProductionWorker object

#Create Employee class
class Employee:
    #Create Employee constructor with two params
    def __init__(self, ename, enumber):
        self.__ename = ename
        self.__enumber = enumber
    #Create getters and setters
    def set_ename(self, ename):
        self.__ename = ename
    def set_enumber(self, enumber):
        self.__enumber = enumber
    def get_ename(self):
        return self.__ename
    def get_enumber(self):
        return self.__enumber

#Create ProductionWorker class, inheriting from Employee
class ProductionWorker(Employee):
    def __init__(self, ename, enumber, shift, pay):
        Employee.__init__(self, ename, enumber)
        self.__shift = shift
        self.__pay = pay
    #Create getters and setters
    def set_shift(self, shift):
        self.__shift = shift
    def set_pay(self, pay):
        self.__pay = pay
    #Check if shift number means day or night, return correct string
    def get_shift(self):
        if self.__shift == "1":
            return "Day"
        elif self.__shift == "2":
            return "Night"
        else:
            return "Invalid shift: " + self.__shift
    def get_pay(self):
        return self.__pay

#Create Main class
class Main:
    #Four variables for employee's info from input
    ename = input("Employee name - ")
    enumber = input("Employee number - ")
    shift = input("Shift (1 or 2) - ")
    pay = input("Pay - ")
    #Create object with arguments from input
    object = ProductionWorker(ename, enumber, shift, pay)
    #Print info using getters
    print("\nName - " +
          object.get_ename() +
          "\nEmployee number - " +
          object.get_enumber() +
          "\nShift - " +
          object.get_shift() +
          "\nPay - " +
          object.get_pay())
