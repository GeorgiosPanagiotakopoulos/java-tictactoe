import java.util.Scanner;

public class TicTacToe {

	public static void main(String[] args) {
        
        // INITIALIZE THE BOARD
        String[][] tictac = new String [3][3];
        for (int i = 0; i <= 2; i++) {
			for (int j = 0; j <= 2; j++) {
				tictac[i][j] = " ";
			}
        }
        // INITIALIZE THE BOARD
        
		// AVAILABLE MOVES ON BOARD COORDINATES
		int [] positionsX = { 0, 0, 0, 1, 2, 2, 2, 1};
		int [] positionsY = { 2, 1, 0, 0, 0, 1, 2, 2};
		// AVAILABLE MOVES ON BOARD COORDINATES

		System.out.println("Welcome to Tic-Tac-Toe!");
		System.out.println("Use the following labels to choose a square:");
		System.out.println("TL = Top-Left, TM = Top-Middle, TR = Top-Right");
		System.out.println("ML = Middle-Left, MR = Middle-Right");
		System.out.println("BL = Bottom-Left, BM = Bottom-Middle, BR = Bottom-Right");
		System.out.println("I'll go first and take the center square.");
		tictac[1][1] = "O";
		gameBoardPrint(tictac);
        
        // USER'S AVAILABLE TURNS
        String [] availablePositions = { "TR","TM","TL","ML","BL","BM","BR","MR"};
		int counter = 0;
		for (int i = 0; i <= 7; i++) {
			if (availablePositions[i] != "") {
				if (counter == 0) {
					counter = 1;
					System.out.print(availablePositions[i] + "");
				} else {
					System.out.print(", " + availablePositions[i] + "");
				}
			}
		}
		System.out.print(".");
        // USER'S AVAILABLE TURNS
		
		//GAME
		int Response = 0;
		int firstTime = 0;
		int care = -5;
		int careB = -5;
		int c;
		for (c = 0; c < 4; c++) {
			// READ USER'S INPUT
			Scanner myObj = new Scanner(System.in);
			System.out.print("Your turn. Where would you like to play?     ");
			String move = myObj.next();
			int i = 0;
			while (true) {
				if (i == 8) {
					System.out.println("That is not a valid move: " + move + ". Try again:");
					move = myObj.next();
					i = -1;
				} else if (move.equals(availablePositions[i])) {
					availablePositions[i] = "";
					int X = positionsX[i];
					int Y = positionsY[i];
					tictac[X][Y] = "X";
					firstTime++;
					break;
				}
				i++;
			}
			System.out.println("You played: " + move);
			gameBoardPrint(tictac);
			// READ USER'S INPUT
			
			//FIRST MOVE'S TYPE
			if (((i%2)==1) & (firstTime == 1)) {
				Response = 1;
			} else if (((i%2)!=1) & (firstTime == 1)) {
				Response = 4;
			}
			//FIRST MOVE'S TYPE
			
			//RESPONSE
			switch (Response) {
				
				case 3:
					if (i == care) {
						i = careB;
					} else {
						i= care;
					}
				c = 50;
				break;
				
				case 2:
					if (care == i) {
						i= (i+6)%8;
						care = (i+4)%8;
						careB= (i+7)%8;
						Response = 3;
					} else {
						i= care;
						c = 50;
					}
					break;
				
				case 1:
					i= (i+1)%8;
					care = (i+4)%8;
					Response = 2;
					break;
					
				case 7:
					i = (i+7)%8;
					while (availablePositions[i].equals("")) {
						i = (i+7)%8;	
					}
					break;
					
				case 6:
					if (care == i) {
						i = (i+7)%8;
						while (availablePositions[i].equals("")) {
							i = (i+7)%8;
						}
						Response = 7;
					} else {
						i= care;
						c = 50;
					}
					break;
					
				case 5:
					if (((care+1)%8) == i) {
						i = (i+1)%8;
						care = (i+1)%8;
						careB = (i+4)%8;
						Response = 3;
					} else if (((care+7)%8) == i) {
						i = (i+6)%8;
						care = (i+4)%8;
						careB = (i+7)%8;
						Response = 3;
					} else if (((care+2)%8) == i) {
						i = (i+7)%8;
						care = (i+4)%8;
						Response = 6;
					} else if (((care+6)%8) == i) {
						i = (i+1)%8;
						care = (i+4)%8;
						Response = 6;
					} else if (((care+3)%8) == i) {
						i = (i+6)%8;
						care = (i+2)%8;
						careB = (i+5)%8;
						Response = 3;
					} else if (((care+5)%8) == i) {
						i = (i+5)%8;
						care = (i+1)%8;
						careB = (i+4)%8;
						Response = 3;
					}
					break;
					
				case 4:
					care = i;
					i= (i+4)%8;
					Response = 5;
					break;
			}
			System.out.println("My move is: " + availablePositions[i]);
			availablePositions[i] = "";
			int X = positionsX[i];
			int Y = positionsY[i];
			tictac[X][Y] = "O";
			gameBoardPrint(tictac);
			//RESPONSE
		}
	//GAME
	//RESULT
	if (c > 10) {
		System.out.println("I win!");
	} else {
		System.out.println("It's a draw!");
	}
	//RESULT
	}	
	// PRINTS BOARD
	public static void gameBoardPrint(String[][] tictac) {
		String UNDERLINE = "\u001B[4m";
	    String RESET = "\u001B[0m";
	    for (int i = 0; i <= 2; i++) {
			for (int j = 0; j <= 2; j++) {
				if (i == 2) {
					System.out.print(tictac[i][j]);
				} else {
					System.out.print(UNDERLINE + tictac[i][j]  + RESET + "" );
				}
				if ((j == 0) || (j == 1)) {
					if ((i == 0) || (i == 1)) {
						System.out.print(UNDERLINE + "|"  + RESET + "");
					} else{
						System.out.print("|");
					}
				}
			}
			System.out.println();
		}
	}
	//PRINTS BOARD
}