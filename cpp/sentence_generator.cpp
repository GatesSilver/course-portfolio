// Name: Steve Gray

#include <iostream>
#include <cstring>

int main() {
	const char* article[] = {"the", "a", "one", "some", "any"};
	const char* noun[] = {"boy", "girl", "dog", "town", "car"};
	const char* verb[] = {"drove", "jumped", "ran", "walked", "skipped"};
	const char* preposition[] = {"to", "from", "over", "under", "on"};
	// Seed number-generator so results aren't the same every time.
	srand(time(0));
	// 20 iterations
	for (int i = 0; i < 20; i++) {
		// Longest sentence may be 34 characters. 50 for good measure.
		char sentence[50] = "";
		// Concatenate an article, noun, verb, preposition, article, noun, and period together with spaces.
		// 5 elements in each array, thus for 0-4, scaling factor = 5 and shift = 0.
		strcat(sentence, article[rand() % 5]);
		strcat(sentence, " ");

		strcat(sentence, noun[rand() % 5]);
		strcat(sentence, " ");

		strcat(sentence, verb[rand() % 5]);
		strcat(sentence, " ");

		strcat(sentence, preposition[rand() % 5]);
		strcat(sentence, " ");

		strcat(sentence, article[rand() % 5]);
		strcat(sentence, " ");

		strcat(sentence, noun[rand() % 5]);
		strcat(sentence, ".");
		// toupper uppercase-ifies the first character.
		sentence[0] = toupper(sentence[0]);
		// Print the sentence and a new line character.
		std::cout << sentence << std::endl;
	}
}
