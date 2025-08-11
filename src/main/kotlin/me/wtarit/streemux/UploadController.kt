package me.wtarit.streemux

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class UploadController {
    @PostMapping("/upload")
    fun upload() = "uploaded"
}