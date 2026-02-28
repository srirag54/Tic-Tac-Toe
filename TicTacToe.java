package com.applications;

import java.util.Scanner;

public class TicTacToe {
static char b[][]= {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
static char player='X'; 
static Scanner sc=new Scanner(System.in);
static void display() {
	System.out.println("-------------");
	
	for(char[] b1:b) {
		System.out.print("|");
		for(char b2:b1) {
			System.out.print(" "+b2+" |");
		}
		System.out.println();
		System.out.println("-------------");
	}
	
}
static boolean win() {
	for(int i=0;i<=2;i++) {
		
			if(b[i][0]==player && b[i][1]==player && b[i][2]==player) {
				System.out.println("matched at "+i+" row ");
				return true;
			}
			else if(b[0][i]==player && b[1][i]==player && b[2][i]==player) {
				System.out.println("matched at "+i+" column ");
				return true;
			}
	}
			 if(b[0][0]==player && b[1][1]==player && b[2][2]==player) {
				 System.out.println("diagonal matched ");
				return true;
			}
			else if(b[0][2]==player && b[1][1]==player && b[2][0]==player) {
				 System.out.println("diagonal matched ");
				return true;
			}

	return false;
}
static boolean draw() {
	for(char[] b1:b) {
		for(char b2:b1) {
			if(b2==' ') {
				return false;
			}
		}
	}
	return true;
}
static void reset() {
	for(int i=0;i<=2;i++) {
		for(int j=0;j<=2;j++) {
			b[i][j]=' ';
		}
	}
}
	public static void main(String[] args) {
		display();
		boolean flag=true;
		do {
			System.out.println("It's "+player+" turn ");
			System.out.println("select the row number to place : ");
			int row=sc.nextInt();
			System.out.println("select the column number to place : ");
			int column=sc.nextInt();
			if(row<0||row>2||column<0||column>2) {
				System.out.println("********Invalid move************");
				System.out.println("Please Try again");
				display();
				continue;
			}
			if(b[row][column]!=' ') {
				System.out.println("Alreay selected!!!  select new one-------- ");
				display();
				continue;
			}
			b[row][column]=player;
			display();
			if(win()) {
				System.out.println(player+" > won the game !!!!!");
				break;
			}
			if(draw()) {
				System.out.println("===============Game drawn================");
				System.out.println("do you want to  continue : ");
				System.out.println("select y or n ");
				char s=sc.next().charAt(0);
				
				
				switch (s) {
				
				case 'y'->{
					 flag=true;
					 reset();
				}
				case 'n'->{
				flag=false;
				System.out.println("game ends here!!!!!!!!!!");
				}
				default->
					System.out.println("invalid option");
				}
					
				
				}
			player=(player=='X')?'O':'X';		
			}while(flag);
			
		}
	
	}


