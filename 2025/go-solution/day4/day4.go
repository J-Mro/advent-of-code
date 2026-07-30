package main

import (
	"bufio"
	"fmt"
	"log"
	"os"
)

func main() {
	filepath := "input.txt"
	file, err := os.Open(filepath)
	if err != nil {
		log.Fatal(err)
	}
	defer file.Close()

	i := 0
	var rows []string
	scanner := bufio.NewScanner(file)
	if err := scanner.Err(); err != nil {
		log.Fatal(err)
	}

	// create a matrix of each row
	for scanner.Scan() {
		line := scanner.Text()
		rows = append(rows, string(line))
	}

	// iterate through  row
	numRows := len(rows)
	numAvailRolls := 0
	for i < numRows {
		// at each row, find an @
		row := rows[i]
		fmt.Println(row)
		lenRow := len(row)
		j := 0
		for j < len(row) {
			numSurroundingRolls := 0

			// if @: inspect the previous row and the next
			// at that index, is there a @ + or - in top, same, or bottom row
			// if yes, add to surrounding counter (no. rolls surrounding current roll)
			// if surrounding > 4, continue
			// else numAvailRolls ++
			if row[j] == '@' {
				// if row at top, or row at bottom, inspect only same and bottom / top row
				// edge case for end of rows too

				if i == 0 {
					// same shelf
					if j != 0 && row[j-1] == '@' {
						numSurroundingRolls++
						// fmt.Println(")
					}
					if j != lenRow-1 && row[j+1] == '@' {
						numSurroundingRolls++
					}
					// bottom shelf
					if rows[i+1][j] == '@' {
						numSurroundingRolls++
					}
					if j != lenRow-1 && rows[i+1][j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && rows[i+1][j-1] == '@' {
						numSurroundingRolls++
					}
				} else if i == numRows-1 {
					// top shelf
					if rows[i-1][j] == '@' {
						numSurroundingRolls++
					}
					if j != lenRow-1 && rows[i-1][j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && rows[i-1][j-1] == '@' {
						numSurroundingRolls++
					}
					// same shelf
					if j != lenRow-1 && row[j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && row[j-1] == '@' {
						numSurroundingRolls++
					}
				} else {
					// top shelf
					if rows[i-1][j] == '@' {
						numSurroundingRolls++
					}
					if j != lenRow-1 && rows[i-1][j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && rows[i-1][j-1] == '@' {
						numSurroundingRolls++
					}
					// same shelf
					if j != lenRow-1 && row[j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && row[j-1] == '@' {
						numSurroundingRolls++
					}
					// bottom shelf
					if rows[i+1][j] == '@' {
						numSurroundingRolls++
					}
					if j != lenRow-1 && rows[i+1][j+1] == '@' {
						numSurroundingRolls++
					}
					if j != 0 && rows[i+1][j-1] == '@' {
						numSurroundingRolls++
					}
				}
				if numSurroundingRolls < 4 {
					numAvailRolls++
				}
			}
			j++
		}
		i++
	}
	fmt.Println(numAvailRolls)
}
