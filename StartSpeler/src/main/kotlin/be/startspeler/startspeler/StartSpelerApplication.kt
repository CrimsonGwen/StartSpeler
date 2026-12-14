package be.startspeler.startspeler

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class StartSpelerApplication

fun main(args: Array<String>) {
    runApplication<StartSpelerApplication>(*args)
}
