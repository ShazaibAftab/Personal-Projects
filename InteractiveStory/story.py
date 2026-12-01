def choose(prompt, options):
    while True:
        answer = input(prompt).strip().lower()

        if answer in options:
            return answer

        print("Choose: " + "/".join(options))


def abyss():
    print("This is the Abyss Tower, where countless climbers chase after their dreams and wishes!")
    print("Your goal is to reach the top of the tower and achieve your dream or wish.")
    approach = choose("Take the stairs or the old lift? (stairs/lift): ", ("stairs", "lift"))

    if approach == "stairs":
        print("Halfway up, a trapped climber asks for help.")
        action = choose("Stop to help, or keep climbing? (help/climb): ", ("help", "climb"))

        if action == "help":
            print("The climber gives you a key. At the summit, it opens the wish chamber.")
            print("Ending: A shared victory.")
            return "shared_victory"

        print("You reach the summit alone, but its locked door will not open.")
        print("Ending: So close.")
        return "so_close"

    print("The lift stops beside a cracked crystal that powers the tower.")
    action = choose("Repair it or take it? (repair/take): ", ("repair", "take"))

    if action == "repair":
        print("The tower wakes, and the lift carries you safely to the wish chamber.")
        print("Ending: The tower's keeper.")
        return "tower_keeper"

    print("The lift loses power. You escape with the crystal, but the summit stays out of reach.")
    print("Ending: A different treasure.")
    return "different_treasure"


def king():
    print("The king keeps his treasure behind a guarded courtyard.")
    approach = choose("Enter in disguise or use the tunnel? (disguise/tunnel): ", ("disguise", "tunnel"))

    if approach == "disguise":
        print("A guard asks why you are carrying an empty bag.")
        action = choose("Tell a joke or run? (joke/run): ", ("joke", "run"))

        if action == "joke":
            print("The king overhears your joke and offers you a job instead of a prison cell.")
            print("Ending: An honest living.")
            return "honest_living"

        print("The guards catch you at the gate. The treasure will have to wait.")
        print("Ending: Caught in the courtyard.")
        return "caught"

    print("The tunnel leads to the treasury and a storeroom of stolen village supplies.")
    action = choose("Take the gold or return the supplies? (gold/supplies): ", ("gold", "supplies"))

    if action == "supplies":
        print("You return the supplies, and the villagers help you disappear before sunrise.")
        print("Ending: The village remembers.")
        return "village_remembers"

    print("You escape with a small bag of gold, leaving the rest behind.")
    print("Ending: A quiet escape.")
    return "quiet_escape"


def dragon():
    print("At the mountain's summit, a dragon guards a chest beside its nest.")
    approach = choose("Speak to the dragon or challenge it? (speak/challenge): ", ("speak", "challenge"))

    if approach == "speak":
        print("The dragon says the chest contains an egg stolen from another nest.")
        action = choose("Return the egg or demand gold? (return/gold): ", ("return", "gold"))

        if action == "return":
            print("You reunite the nests. The dragons reward you with a gem and safe passage.")
            print("Ending: An unexpected ally.")
            return "unexpected_ally"

        print("The dragon sends you down the mountain with a warning and an empty bag.")
        print("Ending: No deal.")
        return "no_deal"

    print("The dragon's first blast blocks the path behind you.")
    action = choose("Use your shield or retreat through a cave? (shield/cave): ", ("shield", "cave"))

    if action == "cave":
        print("You find an exit and a small crystal deposit. You leave the dragon in peace.")
        print("Ending: Live to explore again.")
        return "explore_again"

    print("Your shield holds, but the heat forces you back. You escape without the chest.")
    print("Ending: A narrow escape.")
    return "narrow_escape"


def main():
    routes = {"abyss": abyss, "king": king, "dragon": dragon}

    try:
        while True:
            print("Welcome, Treasure Hunter!")
            path = choose("Would you like to raid the Abyss Tower, rob a king, or face a dragon? (abyss/king/dragon): ", routes)
            routes[path]()

            if choose("Play again? (yes/no): ", ("yes", "no")) == "no":
                break
    except (EOFError, KeyboardInterrupt):
        print("\nThanks for playing.")


if __name__ == "__main__":
    main()
