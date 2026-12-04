# Lab 3 – Control Structures


- **Name:** Pannatat Udomsilp
- **Student ID:** 693040441-1
- **Section:** 2


## Questions


1. What are the two ways the guessing loop in NumberGuessingGame can end, and how does your loop condition check both?
Answer : The first way is guess a number correct before a max_tries and second way is you reach your max_tries and you couldn't guess the answer.and I give value "i" to check if it reach or not.
2. Which loop did you use to keep asking for the max value in ConfigurableNumberGuessingGame, and why does it fit a value that must be read before it can be checked?
Answer : This loop "do {
                        System.out.print("Enter the max value:");
                        max = input.nextInt();
                        if (max< min) 
                            {System.out.println("The max value must be at least equal to the min value.");}
                    }while (max < min);"
        and it fit because declare max value outside the loop and the program can pull the max value to use anytime.
        
3. In NumberGuessingGames, why must the answer be generated inside the loop that repeats the games? What would the player notice if it were generated only once?
Answer : Because if it generate outside the loop the answer will be the same every rounds and the player would notice.




## AI Usage Declaration (Lab 3 trial: does not affect your score)


Answer honestly. Your answers will not affect your score and will not be used to penalize you. Code checks still apply as usual. Copy the block below once for each of Problems 2 and 3.


### Problem ___


1. Did AI write or complete any of your code?
- [X] No, I wrote all of it (using AI to explain concepts or error messages is fine)
- [ ] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)


If yes, name the AI tool and the methods or lines it wrote: ___


2. Which part of your code are you least confident you can explain?
    -Scanner part
___
