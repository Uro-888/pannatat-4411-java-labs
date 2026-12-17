# Lab 4 – Methods and Arrays

- **Name:** Pannatat Udomsilp
- **Student ID:** 693040441-1
- **Section:** 2

## Questions

1. In GuessingGamesWithHistory, why does sortAscending sort a copy of the array, and not the array that it receives? If it sorted the original array, what would the review of the guesses show?
Answer : If it sort the original array when you want to call guess 1,2,3,... it will show the array that already sorted
2. In GuessingGamesWithHistory, why does hasGuessed need the parameter numGuesses? What could go wrong if it checked every element of the guesses array? 
Answer : The method would compare 0 against an empty slot, find a match, and incorrectly return true—even if the player has never guessed 0 before
3. Why does SectionScores create its array with new int[numSections][], and not with new int[numSections][numStudents]?
Answer : Becuase students in each sections are unequal
## AI Usage Declaration (trial: does not change your score)

Answer honestly. Your answers do not change your score, and we will not use them to punish you. Code checks still happen as usual. Copy the block below four times: for Problem 2, Problem 3, Problem 4, and Problem 5.

### Problem ___

1. Did AI write or finish any of your code?
- [X] No, I wrote all of it (using AI to explain concepts or error messages is OK)
- [ ] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)

If yes, write the name of the AI tool and the methods or lines that it wrote: ___

2. Which part of your code are you least sure that you can explain?
Answer : Every loop.