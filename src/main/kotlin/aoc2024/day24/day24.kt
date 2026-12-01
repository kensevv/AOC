package aoc2024.day24

import common.*
import java.util.*

fun main() {
    val exampleInput = ("x00: 1\n" +
            "x01: 0\n" +
            "x02: 1\n" +
            "x03: 1\n" +
            "x04: 0\n" +
            "y00: 1\n" +
            "y01: 1\n" +
            "y02: 1\n" +
            "y03: 1\n" +
            "y04: 1\n" +
            "\n" +
            "ntg XOR fgs -> mjb\n" +
            "y02 OR x01 -> tnw\n" +
            "kwq OR kpj -> z05\n" +
            "x00 OR x03 -> fst\n" +
            "tgd XOR rvg -> z01\n" +
            "vdt OR tnw -> bfw\n" +
            "bfw AND frj -> z10\n" +
            "ffh OR nrd -> bqk\n" +
            "y00 AND y03 -> djm\n" +
            "y03 OR y00 -> psh\n" +
            "bqk OR frj -> z08\n" +
            "tnw OR fst -> frj\n" +
            "gnj AND tgd -> z11\n" +
            "bfw XOR mjb -> z00\n" +
            "x03 OR x00 -> vdt\n" +
            "gnj AND wpb -> z02\n" +
            "x04 AND y00 -> kjc\n" +
            "djm OR pbm -> qhw\n" +
            "nrd AND vdt -> hwm\n" +
            "kjc AND fst -> rvg\n" +
            "y04 OR y02 -> fgs\n" +
            "y01 AND x02 -> pbm\n" +
            "ntg OR kjc -> kwq\n" +
            "psh XOR fgs -> tgd\n" +
            "qhw XOR tgd -> z09\n" +
            "pbm OR djm -> kpj\n" +
            "x03 XOR y03 -> ffh\n" +
            "x00 XOR y04 -> ntg\n" +
            "bfw OR bqk -> z06\n" +
            "nrd XOR fgs -> wpb\n" +
            "frj XOR qhw -> z04\n" +
            "bqk OR frj -> z07\n" +
            "y03 OR x01 -> nrd\n" +
            "hwm AND bqk -> z03\n" +
            "tgd XOR rvg -> z12\n" +
            "tnw OR pbm -> gnj").lines()

    val actualInput = readInputLines(2024, 24)

    val (wires, gates) = parseGateAndWireInput(actualInput)

    val x = getBinaryResultForWireType('x', wires).binaryToDecimal()
    val y = getBinaryResultForWireType('y', wires).binaryToDecimal()
    val desiredBinaryOutput = (x + y).toString(2)

    val actualBinaryOutput = solvePart1(wires, gates, desiredBinaryOutput)
    println(actualBinaryOutput.first.binaryToDecimal())


    // sravnqvam vsichki 0..45 bita v excel s x+y[i] i z[i] v binary za da namerq problemite bitove
    // swap-vam dokato namerq swap, koyto fix-va purviq greshen bit -> i puskam novo sravnenie - taka dokato opravq vsichkite
    // ne stana -> mnogo sa - nz koy e correct ...

    // first problem bit -> z11. attempt fixing it:
//    for (gate in gates) {
//        var fixedCurrentIssue = false
//        for (subGate in gates) {
////            println("IN SUB")
//            val swapped = gates.toMutableList()
//            if(gate == subGate) continue
//            swapped.remove(gate)
//            swapped.remove(subGate)
//            swapped.add(gate.copy(outputWire = subGate.outputWire))
//            swapped.add(subGate.copy(outputWire = gate.outputWire))
//            val attempt = solvePart1(wires, swapped.toList(), desiredBinaryOutput)
//            if (attempt.second) {
//                println("FIX: ${gate.outputWire}  ${subGate.outputWire}")
//                fixedCurrentIssue = true
//                break
//            }
//        }
//        if(fixedCurrentIssue) break
//    }


//    actualBinaryOutput.forEach {
//        println(it)
//    }


//    desiredBinaryOutput.forEach {
//        println(it)
//    }

//    actualBinaryOutput.forEachIndexed { index, c ->
//        if (desiredBinaryOutput[index] != c) {
//            println(index)
//        }
//    }


    // 2 approach -> ot excela izvejdam vischki vruzki, koito se opitah da burte-forcena - iteriram kato kombinacii - bez uspeh
//    val connectedProblemWires = findPotentialProblemGatesFromExcelResults()
//    val swappedCombinations = generateSwappedGateCombinations(connectedProblemWires)
//    for(swap in swappedCombinations) {
//
//    }

    // research v neta za wires, xor/or/and circuit me otvede v https://en.wikipedia.org/wiki/Adder_(electronics)#Ripple-carry_adder
    // s chat gpt ot tuk uspqh da izveda pravilata s mnogo debug/opiti/gledane ruchno/vurtene na cikli i tn
    // vsushnost ne swapvam, namiram greshno suvrazni
    val wrongConnections = getWrongConnectionsForGates(gates)

    println(wrongConnections.sorted().joinToString(","))
}

//private fun lazyCartesianProduct(
//    listA: Iterable<Gate>,
//    listB: Iterable<String>
//): Sequence<Pair<Gate, String>> =
//    sequence {
//        listA.forEach { a ->
//            listB.forEach { b ->
//                yield(a to b)
//            }
//        }
//    }

private fun solvePart1(wires: Map<String, Int>, gates: List<Gate>, desiredXplusY: String): Pair<String, Boolean> {
    val inputWires = wires.toMutableMap()

    var fixedIssue = false

    var limit = 50000

    val queue = LinkedList(gates)
    while (queue.isNotEmpty() && limit > 0) {
        val gate = queue.poll()
        val firstInputWireValue = inputWires[gate.firstInputWire]
        val secondInputWireValue = inputWires[gate.secondInputWire]

        if (firstInputWireValue != null && secondInputWireValue != null) {
            val gateOutputValue = gate.operator.getOutputValue(firstInputWireValue, secondInputWireValue)
            if (gate.outputWire.startsWith("z11")
                && gateOutputValue == desiredXplusY.reversed()[gate.outputWire.drop(1).toInt()].digitToInt()
            ) {
                println(
                    "${gate.outputWire} -> $gateOutputValue;  ${
                        desiredXplusY.reversed()[gate.outputWire.drop(1).toInt()]
                    }"
                )
//                fixedIssue = true
//                break
                // first issue -> Z11, with qjj XOR jdm
            }
            if (gate.outputWire.startsWith("z")
                && gateOutputValue != desiredXplusY.reversed()[gate.outputWire.drop(1).toInt()].digitToInt()
            ) {
                println(
                    "${gate.outputWire} -> $gateOutputValue;  ${
                        desiredXplusY.reversed()[gate.outputWire.drop(1).toInt()]
                    }"
                )
            }
            inputWires[gate.outputWire] = gateOutputValue
        } else {
            queue.add(gate)
        }
        limit--
    }

    return getBinaryResultForWireType('z', inputWires) to fixedIssue

}

private fun getBinaryResultForWireType(wireType: Char, inputWires: Map<String, Int>) = inputWires.asSequence()
    .filter { it.key.startsWith(wireType) }
    .sortedByDescending { it.key }
    .joinToString("") { it.value.toString() }


data class Gate(
    val operator: GateOperator,
    val firstInputWire: String,
    val secondInputWire: String,
    val outputWire: String,
)

enum class GateOperator {
    AND, OR, XOR;

    fun getOutputValue(firstInputWire: Int?, secondInputWire: Int?): Int {
        val first = firstInputWire == 1
        val second = secondInputWire == 1
        val result = when (this) {
            AND -> first && second
            OR -> first || second
            XOR -> first != second
        }
        return if (result) 1 else 0
    }

}

fun parseGateAndWireInput(input: List<String>): Pair<Map<String, Int>, List<Gate>> {
    val wires = mutableMapOf<String, Int>()
    val gates = mutableListOf<Gate>()

    val wiresInput = input.filter { it.contains(": ") }
    val wireRegex = Regex("(\\w+): (\\d+)")

    for (wireLine in wiresInput) {
        val matchResult = wireRegex.matchEntire(wireLine)!!
        val (name, value) = matchResult.destructured
        wires[name] = value.toInt()
    }
    val gatesInput = input.filter { it.contains("->") }
    val gateRegex = Regex("(\\w+) (AND|OR|XOR) (\\w+) -> (\\w+)")

    for (gateLine in gatesInput) {

        val matchResult = gateRegex.matchEntire(gateLine)!!
        val (input1, operator, input2, output) = matchResult.destructured
        val gateOperator = GateOperator.valueOf(operator)
        gates.add(
            Gate(
                operator = gateOperator,
                firstInputWire = input1,
                secondInputWire = input2,
                outputWire = output
            )
        )
    }

    return Pair(wires, gates)
}


private fun String.binaryToDecimal(): Long {
    return this.toLong(2)
}

//fun  combinations(list: List<Gate>, size: Int): List<List<Gate>> {
//    if (size == 0) return listOf(emptyList())
//    if (list.isEmpty()) return emptyList()
//    val head = list.first()
//    val tail = list.drop(1)
//    val withHead = combinations(tail, size - 1).map { it + head }
//    val withoutHead = combinations(tail, size)
//    return withHead + withoutHead
//}

//fun generateSwappedGateCombinations(gates: List<Gate>): List<List<Gate>> {
//
//    val gateCombinations = combinations(gates, 4)
//
//    val result = mutableListOf<List<Gate>>()
//
//    for (combination in gateCombinations) {
//        val outputWirePermutations = combination.map { it.outputWire }.toMutableList().let { wires ->
//            wires.indices.map { i -> wires.rotate(i) }
//        }
//
//        for (perm in outputWirePermutations) {
//            val newGates = gates.map { originalGate ->
//                val index = combination.indexOfFirst { it == originalGate }
//                if (index != -1) {
//                    originalGate.copy(outputWire = perm[index])
//                } else {
//                    originalGate
//                }
//            }
//            result.add(newGates)
//        }
//    }
//
//    return result
//}
//
//fun List<String>.rotate(n: Int): List<String> {
//    val size = this.size
//    return this.drop(n % size) + this.take(n % size)
//}
//private fun findPotentialProblemGatesFromExcelResults() {
//val gatesStrings = ("y04 XOR x04 -> cwr\n" +
//        "wbd AND hfr -> fhk\n" +
//        "y30 XOR x30 -> jgk\n" +
//        "bfd XOR mrk -> z02\n" +
//        "y16 AND x16 -> twg\n" +
//        "x31 XOR y31 -> nrj\n" +
//        "x22 XOR y22 -> vrw\n" +
//        "hmg XOR vws -> z21\n" +
//        "mbj OR jwf -> bfg\n" +
//        "y01 XOR x01 -> hfr\n" +
//        "drq AND wrs -> fvh\n" +
//        "y41 XOR x41 -> wdd\n" +
//        "fvg XOR trw -> z10\n" +
//        "y13 XOR x13 -> mrw\n" +
//        "y34 XOR x34 -> nhv\n" +
//        "nsf AND vwv -> dmw\n" +
//        "y25 AND x25 -> fvp\n" +
//        "knj AND nvk -> pjr\n" +
//        "ctm AND dmn -> bnt\n" +
//        "nrj XOR htv -> z31\n" +
//        "y26 XOR x26 -> kfq\n" +
//        "sbq AND hkg -> vsm\n" +
//        "gss XOR vrw -> z22\n" +
//        "y43 AND x43 -> rwv\n" +
//        "spr OR qcw -> wnv\n" +
//        "ngp OR kvv -> swr\n" +
//        "y40 XOR x40 -> wsw\n" +
//        "hht XOR bfg -> z06\n" +
//        "vws AND hmg -> pmj\n" +
//        "rfn OR sgs -> ncd\n" +
//        "y08 AND x08 -> khp\n" +
//        "x25 XOR y25 -> nvk\n" +
//        "x19 XOR y19 -> mpm\n" +
//        "dmw OR twg -> pvh\n" +
//        "knj XOR nvk -> z25\n" +
//        "fsq AND dqg -> cps\n" +
//        "qsb OR vsm -> chr\n" +
//        "sdc XOR fmv -> z08\n" +
//        "y33 AND x33 -> hrv\n" +
//        "sbq XOR hkg -> qsb\n" +
//        "y00 XOR x00 -> z00\n" +
//        "dgk XOR jgk -> z30\n" +
//        "x03 AND y03 -> wqk\n" +
//        "y17 XOR x17 -> rqq\n" +
//        "rhc XOR qhr -> z09\n" +
//        "bjd OR vcw -> hvw\n" +
//        "x37 XOR y37 -> knp\n" +
//        "knp AND pbm -> spn\n" +
//        "kfq AND qgs -> z26\n" +
//        "x39 AND y39 -> z39\n" +
//        "x33 XOR y33 -> fsq\n" +
//        "y10 AND x10 -> fsw\n" +
//        "rqq XOR pvh -> wmp\n" +
//        "y07 XOR x07 -> wkm\n" +
//        "dbn OR vvq -> vcv\n" +
//        "vcv AND mpm -> cqc\n" +
//        "scb XOR wkm -> z07\n" +
//        "y28 AND x28 -> kvv\n" +
//        "fmk OR grc -> dqg\n" +
//        "ctm XOR dmn -> z44\n" +
//        "y24 XOR x24 -> jhj\n" +
//        "y35 AND x35 -> bkk\n" +
//        "x16 XOR y16 -> vwv\n" +
//        "gvp XOR jdk -> z14\n" +
//        "vfq AND wmp -> dbn\n" +
//        "x29 XOR y29 -> pjv\n" +
//        "cqn OR qvr -> hrk\n" +
//        "wtc AND gdw -> mjd\n" +
//        "x26 AND y26 -> vfk\n" +
//        "vfs AND nrn -> bjd\n" +
//        "cpd XOR hvw -> z28\n" +
//        "mjd OR gnv -> psq\n" +
//        "pgd OR qgn -> gvp\n" +
//        "ggm AND tnh -> dmf\n" +
//        "pvh AND rqq -> ffg\n" +
//        "qjj AND jdm -> ckv\n" +
//        "dgk AND jgk -> mfg\n" +
//        "x23 AND y23 -> gnv\n" +
//        "hvw AND cpd -> ngp\n" +
//        "rcr OR wkv -> nsf\n" +
//        "x36 AND y36 -> rbf\n" +
//        "bkk OR gnp -> bgv\n" +
//        "knp XOR pbm -> z37\n" +
//        "y27 XOR x27 -> nrn\n" +
//        "x22 AND y22 -> hsd\n" +
//        "jdk AND gvp -> ffb\n" +
//        "y21 XOR x21 -> hmg\n" +
//        "sqj OR wvw -> tnh\n" +
//        "vfq XOR wmp -> z18\n" +
//        "tnh XOR ggm -> z43\n" +
//        "jhj AND psq -> ptp\n" +
//        "x18 XOR y18 -> vfq\n" +
//        "ncd XOR jrp -> z32\n" +
//        "x21 AND y21 -> mnt\n" +
//        "x02 XOR y02 -> bfd\n" +
//        "rjs AND cwp -> mcb\n" +
//        "cwp XOR rjs -> z38\n" +
//        "x32 AND y32 -> fmk\n" +
//        "x05 XOR y05 -> sck\n" +
//        "y03 XOR x03 -> nmb\n" +
//        "y35 XOR x35 -> cpb\n" +
//        "vcq AND bgv -> nfm\n" +
//        "x05 AND y05 -> mbj\n" +
//        "bnt OR mhg -> z45\n" +
//        "ktq OR fhk -> mrk\n" +
//        "hfr XOR wbd -> z01\n" +
//        "dqg XOR fsq -> z33\n" +
//        "cwr AND www -> cqn\n" +
//        "y12 XOR x12 -> dnj\n" +
//        "qnk OR mbb -> fmv\n" +
//        "jhj XOR psq -> z24\n" +
//        "y12 AND x12 -> rvj\n" +
//        "bfd AND mrk -> hwt\n" +
//        "gdm OR wqk -> www\n" +
//        "cpb AND wnv -> gnp\n" +
//        "y13 AND x13 -> pgd\n" +
//        "khp OR jhv -> rhc\n" +
//        "hsd OR bdv -> gdw\n" +
//        "fmv AND sdc -> jhv\n" +
//        "chr XOR wsw -> z40\n" +
//        "sck AND hrk -> jwf\n" +
//        "bng OR fsw -> jdm\n" +
//        "x07 AND y07 -> mbb\n" +
//        "gfc XOR wdd -> z41\n" +
//        "kfq XOR qgs -> gvm\n" +
//        "rvj OR pjk -> mmk\n" +
//        "x29 AND y29 -> crg\n" +
//        "x09 AND y09 -> csw\n" +
//        "mcb OR cdq -> hkg\n" +
//        "spn OR mbq -> rjs\n" +
//        "trw AND fvg -> bng\n" +
//        "y31 AND x31 -> rfn\n" +
//        "sck XOR hrk -> z05\n" +
//        "cwr XOR www -> z04\n" +
//        "nhv XOR ptb -> z34\n" +
//        "y20 AND x20 -> svn\n" +
//        "nmb AND qkc -> gdm\n" +
//        "htv AND nrj -> sgs\n" +
//        "bgv XOR vcq -> z36\n" +
//        "mpm XOR vcv -> z19\n" +
//        "y41 AND x41 -> rbk\n" +
//        "x24 AND y24 -> ngs\n" +
//        "ckv OR gjc -> sfm\n" +
//        "sfw OR hwt -> qkc\n" +
//        "hrv OR cps -> ptb\n" +
//        "fvp OR pjr -> qgs\n" +
//        "jgs XOR ptj -> z15\n" +
//        "swr XOR pjv -> z29\n" +
//        "scb AND wkm -> qnk\n" +
//        "x34 AND y34 -> qcw\n" +
//        "x27 AND y27 -> vcw\n" +
//        "x06 XOR y06 -> hht\n" +
//        "x18 AND y18 -> vvq\n" +
//        "mrw XOR mmk -> z13\n" +
//        "y15 XOR x15 -> jgs\n" +
//        "jfc OR fct -> gfc\n" +
//        "ckj OR rbk -> ntc\n" +
//        "x38 AND y38 -> cdq\n" +
//        "vfk OR gvm -> vfs\n" +
//        "wkt XOR ntc -> z42\n" +
//        "crg OR kpw -> dgk\n" +
//        "kmw OR ffb -> ptj\n" +
//        "tfp OR qdd -> scb\n" +
//        "y28 XOR x28 -> cpd\n" +
//        "y00 AND x00 -> wbd\n" +
//        "y40 AND x40 -> jfc\n" +
//        "dnj XOR sfm -> z12\n" +
//        "y38 XOR x38 -> cwp\n" +
//        "x37 AND y37 -> mbq\n" +
//        "nrn XOR vfs -> z27\n" +
//        "y39 XOR x39 -> sbq\n" +
//        "mmk AND mrw -> qgn\n" +
//        "gss AND vrw -> bdv\n" +
//        "fvh OR svn -> vws\n" +
//        "qkc XOR nmb -> z03\n" +
//        "qjj XOR jdm -> z11\n" +
//        "cpb XOR wnv -> z35\n" +
//        "x14 XOR y14 -> jdk\n" +
//        "y09 XOR x09 -> qhr\n" +
//        "x11 XOR y11 -> gjc\n" +
//        "chr AND wsw -> fct\n" +
//        "ptj AND jgs -> wkv\n" +
//        "swr AND pjv -> kpw\n" +
//        "x20 XOR y20 -> wrs\n" +
//        "y44 AND x44 -> mhg\n" +
//        "y19 AND x19 -> qhw\n" +
//        "y42 AND x42 -> wvw\n" +
//        "gfc AND wdd -> ckj\n" +
//        "cqc OR qhw -> drq\n" +
//        "y08 XOR x08 -> sdc\n" +
//        "y42 XOR x42 -> wkt\n" +
//        "y17 AND x17 -> pqv\n" +
//        "qwj OR csw -> trw\n" +
//        "ptb AND nhv -> spr\n" +
//        "y44 XOR x44 -> dmn\n" +
//        "rwv OR dmf -> ctm\n" +
//        "y23 XOR x23 -> wtc\n" +
//        "sfm AND dnj -> pjk\n" +
//        "pmj OR mnt -> gss\n" +
//        "hht AND bfg -> tfp\n" +
//        "nsf XOR vwv -> z16\n" +
//        "pqv OR ffg -> z17\n" +
//        "gdw XOR wtc -> z23\n" +
//        "x30 AND y30 -> fnf\n" +
//        "nfm OR rbf -> pbm\n" +
//        "x32 XOR y32 -> jrp\n" +
//        "y11 AND x11 -> qjj\n" +
//        "x04 AND y04 -> qvr\n" +
//        "ncd AND jrp -> grc\n" +
//        "wkt AND ntc -> sqj\n" +
//        "x36 XOR y36 -> vcq\n" +
//        "x01 AND y01 -> ktq\n" +
//        "x15 AND y15 -> rcr\n" +
//        "fnf OR mfg -> htv\n" +
//        "y14 AND x14 -> kmw\n" +
//        "x10 XOR y10 -> fvg\n" +
//        "x06 AND y06 -> qdd\n" +
//        "wrs XOR drq -> z20\n" +
//        "y43 XOR x43 -> ggm\n" +
//        "ngs OR ptp -> knj\n" +
//        "rhc AND qhr -> qwj\n" +
//        "y02 AND x02 -> sfw").lines()
//
//val compare = listOf(
//    "dqg",
//    "ncd",
//    "nrj",
//    "dgk",
//    "swr",
//    "cpd",
//    "nrn",
//    "kfq",
//    "mpm",
//    "vfq",
//    "pqv",
//    "dnj",
//    "qjj",
//    "x39",
//    "fsq",
//    "jrp",
//    "htv",
//    "jgk",
//    "pjv",
//    "hvw",
//    "vfs",
//    "qgs",
//    "vcv",
//    "wmp",
//    "ffg",
//    "sfm",
//    "jdm",
//    "y39",
//    "z33",
//    "z32",
//    "z31",
//    "z30",
//    "z29",
//    "z28",
//    "z27",
//    "z26",
//    "z19",
//    "z18",
//    "z17",
//    "z12",
//    "z11",
//    "z39",
//)

fun getWrongConnectionsForGates(gates: List<Gate>): Set<String> {
    val wrongConnections = mutableSetOf<String>()
    for (gate in gates) {
        // -> z..: output bits - form binary number representing binary x+y
        // XOR -> Addition
        if (gate.outputWire.startsWith("z") && gate.operator != GateOperator.XOR && gate.outputWire != "z45") { // z45 izglejda ok ot excela vupreki operatora...
            wrongConnections.add(gate.outputWire)
        }
        // tursim x+y binary v z, tuk XOR -> addition se prilaga na Ne X / Y, malko sus
        if (gate.operator == GateOperator.XOR && gate.outputWire[0] !in "z" && gate.firstInputWire[0] !in "xy" && gate.secondInputWire[0] !in "xy") {
            wrongConnections.add(gate.outputWire)
        }
        // AND -> prenosen bit ot x/y komobinacii -> and gate producira rezultat po kusno kudeto opratora ne e OR -> ne prenasq bitove
        if (gate.operator == GateOperator.AND && "x00" !in listOf(gate.firstInputWire, gate.secondInputWire)) {
            for (subGate in gates) {
                if ((gate.outputWire == subGate.firstInputWire || gate.outputWire == subGate.secondInputWire) && subGate.operator != GateOperator.OR) {
                    wrongConnections.add(gate.outputWire)
                }
            }
        }
        // oh.. XOR izchislqva addition na bitove - trqbva da rabotqt s X / Y; Ako posle se izpolzva pri OR vmesto direktno da pishe v bit na Z vmesto da minava prez OR, koeto ne prenasq bitove
        if (gate.operator == GateOperator.XOR) {
            for (subGate in gates) {
                if ((gate.outputWire == subGate.firstInputWire || gate.outputWire == subGate.secondInputWire) && subGate.operator == GateOperator.OR) {
                    wrongConnections.add(gate.outputWire)
                }
            }
        }
    }
    return wrongConnections.take(8).toSet()
}

//
//val res = gatesStrings.filter {
//    compare.any { com ->
//        it.contains("-> $com")
//    }
//}
//
//res.forEach {
//    println(it)
//}

//}
