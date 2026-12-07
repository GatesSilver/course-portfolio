//Name: Steve Gray
//Documents the array class
#include <iostream>
#include <stdexcept>
#include <typeinfo>
#include "Array.h"
using namespace std;

template<typename T> void process(Array<T> &arrayFirst, Array<T> &arraySecond) { // Process passed arrays, manipulating & printing data
	   // print integers1 size and contents
	   cout << "Size of first Array object is "
	      << arrayFirst.getSize()
	      << "\nArray after initialization:\n" << arrayFirst;

	   // print integers2 size and contents
	   cout << "\nSize of second Array object is "
	      << arraySecond.getSize()
	      << "\nArray after initialization:\n" << arraySecond;

	   // input and print integers1 and integers2
	   cout << "\nEnter " << (arrayFirst.getSize() + arraySecond.getSize()) << " " << typeid(T).name() << " values:" << endl;
	   cin >> arrayFirst >> arraySecond;

	   cout << "\nAfter input, the Arrays contain:\n"
	      << "First Array object:\n" << arrayFirst
	      << "Second Array object:\n" << arraySecond;

	   // use overloaded assignment (=) operator
	   cout << "\nAssigning second Array object to the first Array object:" << endl;
	   arrayFirst = arraySecond; // note target Array is smaller

	   cout << "First Array object:\n" << arrayFirst
		   << "Second Array object:\n" << arraySecond;

	   // use overloaded equality (==) operator
	   cout << "\nEvaluating for equality" << endl;

	   if ( arrayFirst == arraySecond )
	      cout << "The Array objects are equal" << endl;
	   else
		   cout << "The Array objects are not equal" << endl;

	   // use overloaded subscript operator to create rvalue
	   cout << "\nValue of first element in first Array object is " << arrayFirst[ 0 ] << endl;
} // end process function


int main()
{
   Array<int> integers1(2); // 2-element Array
   Array<int> integers2; // 3-element Array by default
   process(integers1, integers2);

   Array<char> chars1(2); // 2-element Array
   Array<char> chars2; // 3-element Array by default
   process(chars1, chars2);

   Array<double> doubles1(2); // 2-element Array
   Array<double> doubles2; // 3-element Array by default
   process(doubles1, doubles2);





} // end main

