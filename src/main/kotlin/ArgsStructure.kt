package io.github.ahaququq

import com.xenomachina.argparser.ArgParser
import com.xenomachina.argparser.InvalidArgumentException
import java.io.File

class ArgsStructure(parser: ArgParser) {
	val input by parser.positionalList("INPUT", "Input files") {
		File(this)
	}.addValidator {
		for (file in value) {
			if (!file.exists()) throw InvalidArgumentException(
				"File '$file' does not exist!"
			)
			if (!file.isFile) throw InvalidArgumentException(
				"'$file' does not point to a file!"
			)
			if (!file.canRead()) throw InvalidArgumentException(
				"File '$file' can not be read!"
			)
		}
	}

	val output by parser.storing("-o", "--output", help = "Output file", argName = "OUTPUT") {
		File(this)
	}.addValidator {
		if (!value.canWrite() && value.exists()) throw InvalidArgumentException(
			"Can't write to '$value'!"
		)
	}
}