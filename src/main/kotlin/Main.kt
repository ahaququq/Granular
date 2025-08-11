package io.github.ahaququq

import com.xenomachina.argparser.ArgParser

fun main(vararg argStrings: String) {
	for (arg in argStrings) {
		println(arg)
	}

	val args = ArgParser(argStrings).parseInto(::ArgsStructure)
}