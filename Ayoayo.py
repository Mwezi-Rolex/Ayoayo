binAmount = [4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 4, 0]

playing = True

playerOne = True

messageCode = 0

giveAwayPile = -1

lastRecipient = -1

chosenBin = -1

while(playing):

    message = ""
    if playerOne and messageCode == 0:
        message = "Player 1's turn"
    elif not(playerOne) and messageCode == 0:
        message = "Player 2's turn"
    elif playerOne and messageCode == -2:
        message = "Invalid input. Please try again, Player 1."
    elif not(playerOne) and messageCode == -2:
        message = "Invalid input. Please try again, Player 2."
    elif playerOne and messageCode == -1:
        message = "You must choose a non-empty bin, Player 1."
    elif not(playerOne) and messageCode == -1:
        message = "You must choose a non-empty bin, Player 2."

    print("")
    print(message)
    print("")
    messageCode = 0

    i = 0
    for element in binAmount:
        binAmount[i] = int(binAmount[i])
        if int(binAmount[i]) < 10:
            binAmount[i] = "" + str(binAmount[i])
        else:
            binAmount[i] = str(binAmount[i])
        i = i + 1
    # end of the for loop

    if not(playerOne):
            print("    a   b   c   d   e   f")

    print("+----+----+----+----+----+----+----+----+")
    print("|    |" + binAmount[12] + "|" + binAmount[11] 
          + "|" + binAmount[10] + "|" + binAmount[ 9] 
          + "|" + binAmount[8] + "|" + binAmount[7] + "|    |")
    print("|" + binAmount[13] + "|----+----+----+----+----+----|" + binAmount[6] + "|")
    print("|    |" + binAmount[0] + "|" + binAmount[1] 
          + "|" + binAmount[2] + "|" + binAmount[3] 
          + "|" + binAmount[4] + "|" + binAmount[5] + "|    |")
    print("+----+----+----+----+----+----+----+----+")

    if playerOne:
        print("      f     e     d    c    b    a")

    userInput = input("Enter a letter to choose a bin or enter 'q' to QUIT: ")

    if userInput == "q":
        playing = False
        chosenBin = 0
    elif playerOne and userInput == "a":
        chosenBin = 5
    elif playerOne and userInput == "b":
        chosenBin = 4    
    elif playerOne and userInput == "c":
        chosenBin = 3    
    elif playerOne and userInput == "d":
        chosenBin = 2    
    elif playerOne and userInput == "e":
        chosenBin = 1    
    elif playerOne and userInput == "f":
        chosenBin = 0
    elif not(playerOne) and userInput == "a":
        chosenBin = 12
    elif not(playerOne) and userInput == "b":
        chosenBin = 11
    elif not(playerOne) and userInput == "c":
        chosenBin = 10
    elif not(playerOne) and userInput == "d":
        chosenBin = 9
    elif not(playerOne) and userInput == "e":
        chosenBin = 8
    elif not(playerOne) and userInput == "f":
        chosenBin = 7
    else:
        chosenBin = -2
        messageCode = -2 # invalid input

    print(f"Chosen Bin: {chosenBin}")

    if int(chosenBin) == -2:
        giveAwayPile = binAmount[chosenBin]
        binAmount[chosenBin] = 0
        
        if int(giveAwayPile) <= 0:
            messageCode = -1 # empty bin was chosen

    print(f"GiveAwayPile: {giveAwayPile}")
    print(f"Bin Amounts: {binAmount}")

    recipient = chosenBin + 1

    while(int(giveAwayPile) > 0):
        if(playerOne and recipient == 13):
            recipient = 0
        if(not(playerOne) and int(recipient) == 6):
            recipient = 7
        binAmount[recipient] = int(binAmount[recipient]) + 1
        giveAwayPile = int(giveAwayPile) - 1
        recipient = int(recipient) + 1
        if recipient > 13:
            recipient = 0

        print(f"Recipient: {recipient}, Bin Amounts: {binAmount}, GiveAwayPile: {giveAwayPile}")

        if int(giveAwayPile) == 0:
            lastRecipient = recipient
        else:
            recipient = int(recipient) + 1

            if int(recipient) > 13:
                recipient = 0

    if(playerOne and int(lastRecipient) == 6):
        playerOne = True
        binAmount[0]
    elif(playerOne and int(binAmount[lastRecipient]) == 1 and lastRecipient < 6):
        binAmount[6] = int (binAmount[6]) + int(binAmount[lastRecipient]) + int(binAmount[12 - int(lastRecipient)])
        binAmount[lastRecipient] = 0
        binAmount[12 - int(lastRecipient)] = 0
        playerOne = not(playerOne)
    elif(not(playerOne) and int(lastRecipient) == 13):
        playerOne = False
    elif(not(playerOne) and int(binAmount[lastRecipient]) == 1 and lastRecipient > 6):
        binAmount[13] = int (binAmount[13]) + int(binAmount[lastRecipient]) + int(binAmount[12 - int(lastRecipient)])
        binAmount[lastRecipient] = 0
        binAmount[12 - int(lastRecipient)] = 0
        playerOne = not(playerOne)
    elif(int(messageCode) >= 0):
        playerOne = not(playerOne)


    # checking for end game
    sideOne = 0
    sideTwo = 0

    for j in range(6):
        sideOne = int(sideOne) + int(binAmount[j])
        sideTwo = int(sideTwo) + int(binAmount[j + 7])
    
    if(int(sideOne)==0 or int(sideTwo)==0):
        playing = False
        print("Game Over")
        binAmount[6] = int(binAmount[6]) + int(sideOne)
        binAmount[13] = int(binAmount[13]) + int(sideTwo)
        
        for k in range(6):
            binAmount[k] = 0
            binAmount[k + 7] = 0
# end of the while loop
print("")
print("The game is over!") 

if int(binAmount[13]) < int(binAmount[6]):
    print("Player 1 has won the game!") 
elif int(binAmount[13]) > int(binAmount[6]):
    print("Player 2 has won the game!")
else:
    print("The game ended in a draw!")

i = 0
for element in binAmount:
    binAmount[i] = int(binAmount[i])
    if int(binAmount[i]) < 10:
        binAmount[i] = "" + str(binAmount[i])
    else:
        binAmount[i] = str(binAmount[i])
    i = i + 1
# end of the for loop

    if not(playerOne):
            print("    a   b   c   d   e   f")

print("+----+----+----+----+----+----+----+----+")
print("|    |" + binAmount[12] + "|" + binAmount[11] 
        + "|" + binAmount[10] + "|" + binAmount[ 9] 
        + "|" + binAmount[8] + "|" + binAmount[7] + "|    |")
print("|" + binAmount[13] + "|----+----+----+----+----+----|" + binAmount[6] + "|")
print("|    |" + binAmount[0] + "|" + binAmount[1] 
        + "|" + binAmount[2] + "|" + binAmount[3] 
        + "|" + binAmount[4] + "|" + binAmount[5] + "|    |")
print("+----+----+----+----+----+----+----+----+")