# Reflection

The part I got stuck on was understanding how to calculate everyone's share and keep track of individual balances when different people pay for expenses. I solved this by using `HashMap` to store each person's balance and updating it whenever a new expense is added.

I chose `ArrayList` to store roommates and expenses because their number can vary, and `HashMap` to manage balances easily. Next time, I would add an option to save expense records so they can be viewed even after closing the program.