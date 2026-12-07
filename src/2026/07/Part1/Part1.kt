package `2026`.`07`.Part1

import readInput
import kotlin.div

class Coords(val x: Int, val y: Int) {

}

enum class InstrType {
    AT, FROM, BETWEEN
}

class Instruction {
    val type: InstrType
    val coords: Coords
    val pointA: String
    val pointB: String

    constructor(coords: Coords) {
        this.type = InstrType.AT
        this.coords = coords
        this.pointA = ""
        this.pointB = ""
    }

    constructor(coords: Coords, pointA: String) {
        type = InstrType.FROM
        this.coords = coords
        this.pointA = pointA
        this.pointB = ""
    }

    constructor(pointA: String, pointB: String) {
        type = InstrType.BETWEEN
        this.coords = Coords(0, 0)
        this.pointA = pointA
        this.pointB = pointB
    }
}

fun find(target: Instruction?, parsedInput: HashMap<String, Instruction>): Coords {
    val foundX: Int
    val foundY: Int

    when(target?.type) {
        InstrType.AT -> {
            foundX = target.coords.x
            foundY = target.coords.y
        }
        InstrType.FROM -> {
            val nextCoords = find(parsedInput[target.pointA], parsedInput)
            foundX = nextCoords.x + target.coords.x
            foundY = nextCoords.y + target.coords.y
        }
        InstrType.BETWEEN -> {
            val firstCoords  = find(parsedInput[target.pointA], parsedInput)
            val secondCoords = find(parsedInput[target.pointB], parsedInput)
            foundX = (firstCoords.x + secondCoords.x) / 2
            foundY = (firstCoords.y + secondCoords.y) / 2
        }
        null -> {
            foundX = 0
            foundY = 0
        }
    }

    return Coords(foundX, foundY)
}

fun main() {
    val input = readInput("2026/07/input")
    val parsedInput = HashMap<String, Instruction>()

    for (line in input) {
        val split = line.split(' ', ',')
        val instruction: Instruction

        if(split[1] == "is" && split[2] == "at") {
            val coords = Coords(split[3].toInt(), split[4].toInt())
            instruction = Instruction(coords)
        }
        else if(split[1] == "is" && split[4] == "from") {
            val coords = Coords(split[2].toInt(), split[3].toInt())
            instruction = Instruction(coords, split[5])
        }
        else {
            instruction = Instruction(split[3], split[5])
        }

        parsedInput[split[0]] = instruction
    }

    val finalX: Int
    val finalY: Int

    val shovelInstructions = parsedInput["SHOVEL"]

    when(shovelInstructions?.type) {
        InstrType.AT -> {
            finalX = shovelInstructions.coords.x
            finalY = shovelInstructions.coords.y
        }
        InstrType.FROM -> {
            val nextCoords = find(parsedInput[shovelInstructions.pointA], parsedInput)
            finalX = nextCoords.x + shovelInstructions.coords.x
            finalY = nextCoords.y + shovelInstructions.coords.y
        }
        InstrType.BETWEEN -> {
            val firstCoords  = find(parsedInput[shovelInstructions.pointA], parsedInput)
            val secondCoords = find(parsedInput[shovelInstructions.pointB], parsedInput)
            finalX = (firstCoords.x + secondCoords.x) / 2
            finalY = (firstCoords.y + secondCoords.y) / 2
        }
        null -> {
            finalX = 0
            finalY = 0
        }
    }

    println("$finalX,$finalY")
}
