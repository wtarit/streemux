package me.wtarit.streemux

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
open class StreemuxApplication

fun main(args: Array<String>) {
    runApplication<StreemuxApplication>(*args)
}
